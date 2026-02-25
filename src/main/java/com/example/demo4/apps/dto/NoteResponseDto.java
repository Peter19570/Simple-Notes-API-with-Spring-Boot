package com.example.demo4.apps.dto;

import java.time.Instant;
import java.util.UUID;

import lombok.Builder;

@Builder
public record NoteResponseDto(
                UUID id,
                String title,
                String body,
                Instant createdAt) {
}
