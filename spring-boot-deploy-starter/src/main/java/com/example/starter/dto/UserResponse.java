package com.example.starter.dto;

import com.example.starter.entity.User;
import com.example.starter.enums.UserType;
import java.math.BigDecimal;
import java.time.Instant;

public record UserResponse(
        Long id,
        String email,
        String fullName,
        UserType userType,
        BigDecimal walletBalance,
        boolean active,
        int warningCount,
        Instant createdAt
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                user.getUserType(),
                user.getWalletBalance(),
                user.isActive(),
                user.getWarningCount(),
                user.getCreatedAt()
        );
    }
}