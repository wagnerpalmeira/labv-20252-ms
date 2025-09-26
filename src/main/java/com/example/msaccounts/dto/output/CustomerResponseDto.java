package com.example.msaccounts.dto.output;

import java.util.UUID;

public record CustomerResponseDto(
        UUID uuid,
        String name,
        String email,
        String mobileNumber
) {
}
