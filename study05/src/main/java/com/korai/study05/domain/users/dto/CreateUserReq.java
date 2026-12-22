package com.korai.study05.domain.users.dto;

import com.korai.study05.domain.users.entity.User;
import jakarta.validation.constraints.Email;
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

    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-zA-Z])[a-zA-Z0-9!@#$%^&*()._-]{6,16}$", message = "6자 이상 16자 이하, 영어와 숫자의 조합으로 구성")
    private String password;

    @Pattern(regexp = "^[가-힇]{2,15}$", message = "2자 이상 한글로 구성")
    private String name;

    @NotNull
    @Email(message = "올바른 이메일 형식이 아닙니다.")
    private String email;

    public User toUser() {
        return new User(0, username, password, name, email);
    }
}
