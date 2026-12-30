package com.korai.study06.domain.user.service;

import com.korai.study06.domain.mail.service.MailService;
import com.korai.study06.domain.user.dto.SignupRequest;
import com.korai.study06.domain.user.dto.TokenPair;
import com.korai.study06.domain.user.entity.RefreshToken;
import com.korai.study06.domain.user.entity.User;
import com.korai.study06.domain.user.entity.UserCredentials;
import com.korai.study06.domain.user.entity.UserRoles;
import com.korai.study06.domain.user.mapper.RefreshTokenMapper;
import com.korai.study06.domain.user.mapper.UserCredentialsMapper;
import com.korai.study06.domain.user.mapper.UserMapper;
import com.korai.study06.domain.user.mapper.UserRolesMapper;
import com.korai.study06.global.exception.BusinessException;
import com.korai.study06.global.exception.ErrorCode;
import com.korai.study06.global.util.jwt.JwtProperties;
import com.korai.study06.global.util.jwt.JwtProvider;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.HexFormat;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserMapper userMapper;
    private final UserCredentialsMapper userCredentialsMapper;
    private final UserRolesMapper userRolesMapper;
    private final RefreshTokenMapper refreshTokenMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final MailService mailService;

    public void emailVerified(String token) {
        try {
            Claims claims = jwtProvider.parse(token, "email_verified");
            int userId = Integer.parseInt(claims.getSubject());
            userMapper.updateEmailVerified(userId);

        } catch (JwtException e) {
            throw new BusinessException(ErrorCode.JWT_ERROR);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public void signup(SignupRequest signupRequest) {
        User foundUser = userMapper.findUserByNickname(signupRequest.getNickname());
        if (foundUser != null) {
            throw new BusinessException(ErrorCode.NICKNAME_DUPLICATE);
        }

        User newUser = signupRequest.toUser();
        userMapper.insert(newUser);
        UserCredentials userCredentials = signupRequest.toUserCredentials(newUser.getUserId(), passwordEncoder);
        userCredentialsMapper.insert(userCredentials);
        UserRoles userRoles = UserRoles.builder()
                .userId(newUser.getUserId())
                .roleId(2)
                .build();
        userRolesMapper.insert(userRoles);

        mailService.sendSignupEmailVerified(newUser.getEmail(), newUser.getUserId());
    }

    @Transactional(rollbackFor = Exception.class)
    public TokenPair login(String nickname, String password) {
        User foundUser = userMapper.findUserByNickname(nickname);
        if (foundUser == null) {
            throw new BusinessException(ErrorCode.UNAUTHENTICATED);
        }
        // 로그인 시도한 비밀번호 = 1q2w3e4r!, DB에 저장된 비밀번호 = sdfihw098idhf328rhf2i3hf23hf8932fu
        if (!passwordEncoder.matches(password, foundUser.getUserCredentials().getPasswordHash())) {
            throw new BusinessException(ErrorCode.UNAUTHENTICATED);
        }

        if (!foundUser.isEmailVerified()) {
            throw new BusinessException(ErrorCode.UNAUTHENTICATED_EMAIL);
        }

        return issueTokens(foundUser);
    }

    private TokenPair issueTokens(User user) {
        String accessToken = jwtProvider.createAccessToken(user.getUserId(), user.getUserRoles().getFirst().getRole().getName());
        String refreshToken = jwtProvider.createRefreshToken(user.getUserId());

        RefreshToken newRefreshToken = RefreshToken.builder()
                .userId(user.getUserId())
                .tokenHash(sha256(refreshToken))
                .expiresAt(LocalDateTime.now().plus(jwtProvider.getJwtProperties().getRefreshExpiration()))
                .build();

        refreshTokenMapper.insert(newRefreshToken);

        return new TokenPair(accessToken, refreshToken);
    }

    private String sha256(String value) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(value.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

}
