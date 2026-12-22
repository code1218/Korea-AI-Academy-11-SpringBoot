package com.korai.study05.domain.users.entity;

import com.korai.study05.domain.users.dto.UserResp;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private int userId;
    private String username;
    private String password;
    private String name;
    private String email;

    public UserResp toUserResp() {
        return new UserResp(userId, username, name, email);
    }
}











