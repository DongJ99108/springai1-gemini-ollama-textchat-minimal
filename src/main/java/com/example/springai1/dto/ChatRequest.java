package com.example.springai1.dto;

public record ChatRequest(
        String provider,
        String message
) {
}
