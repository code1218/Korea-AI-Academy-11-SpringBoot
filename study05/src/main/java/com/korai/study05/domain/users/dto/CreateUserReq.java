package com.korai.study05.domain.users.dto;

import com.korai.study05.domain.users.entity.User;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserReq {
    @Pattern(regexp = "^(?=.*[a-z0-9])[a-z0-9]{3,16}$", message = "3자 이상 16자 이하, 영어 또는 숫자로 구성")
    private String username;
    private String password;
    private String name;
    private String email;

    public User toUser() {
        return new User(0, username, password, name, email);
    }
}
