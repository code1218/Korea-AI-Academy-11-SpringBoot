package com.korai.study06.domain.user.entity;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private int userId;
    private String email;
    private String emailVerified;
    private String nickname;
    private String status;  // ACTIVE(정상), SUSPENDED(정지), WITHDRAWN(탈퇴)
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
