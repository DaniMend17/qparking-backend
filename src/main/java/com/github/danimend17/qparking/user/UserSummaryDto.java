package com.github.danimend17.qparking.user;

public record UserSummaryDto(
        Long userId,
        String username,
        String phoneNumber
) {
}
