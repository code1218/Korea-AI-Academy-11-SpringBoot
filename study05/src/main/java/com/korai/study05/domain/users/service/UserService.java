package com.korai.study05.domain.users.service;

import com.korai.study05.domain.posts.service.PostService;
import com.korai.study05.domain.users.dto.CreateUserReq;
import com.korai.study05.domain.users.dto.UserResp;
import com.korai.study05.domain.users.entity.User;
import com.korai.study05.domain.users.mapper.UserMapper;
import com.korai.study05.global.exception.BusinessException;
import com.korai.study05.global.exception.ErrorCode;
import com.korai.study05.global.response.PageResponse;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;

    public Map<String, Integer> register(CreateUserReq createUserReq) {
        User foundUser = userMapper.findUserByUsername(createUserReq.getUsername());
        if (foundUser != null) {
            throw new BusinessException(ErrorCode.USERNAME_DUPLICATE);
        }

        User user = createUserReq.toUser();
        System.out.println("전: " + user.getUserId());
        userMapper.insert(user);
        System.out.println("후: " + user.getUserId());
        return Map.of("userId", user.getUserId());
    }

    public PageResponse<UserResp> getUsers(int page, int size) {
        int offset = (page - 1) * size;

        List<User> foundUsers = userMapper.findUsers(offset, size);
        int totalElements = userMapper.countUsers();
//        List<UserResp> content = foundUsers.stream().map(User::toUserResp).toList();
        List<UserResp> content = foundUsers.stream().map(user -> user.toUserResp()).toList();

        return new PageResponse<>(content, page, size, totalElements);
    }
}















