package com.example.msaccounts.dto.output;

public record CustomerResponseDto(
        String name,
        String email,
        String mobileNumber
) {
}
