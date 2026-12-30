package com.korai.study06.domain.user.entity;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    private int userId;
    private String email;
    private boolean emailVerified;
    private String nickname;
    private String status;  // ACTIVE(정상), SUSPENDED(정지), WITHDRAWN(탈퇴)
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private UserCredentials userCredentials;
    private List<UserRoles> userRoles;
}
