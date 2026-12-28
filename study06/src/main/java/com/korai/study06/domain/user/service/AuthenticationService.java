package com.korai.study06.domain.user.service;

import com.korai.study06.domain.user.dto.SignupRequest;
import com.korai.study06.domain.user.entity.User;
import com.korai.study06.domain.user.entity.UserCredentials;
import com.korai.study06.domain.user.entity.UserRoles;
import com.korai.study06.domain.user.mapper.UserCredentialsMapper;
import com.korai.study06.domain.user.mapper.UserMapper;
import com.korai.study06.domain.user.mapper.UserRolesMapper;
import com.korai.study06.global.exception.BusinessException;
import com.korai.study06.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserMapper userMapper;
    private final UserCredentialsMapper userCredentialsMapper;
    private final UserRolesMapper userRolesMapper;
    private final PasswordEncoder passwordEncoder;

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

    }

}
