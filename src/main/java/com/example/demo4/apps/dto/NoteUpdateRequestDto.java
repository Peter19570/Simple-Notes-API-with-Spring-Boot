package com.example.demo4.apps.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record NoteUpdateRequestDto(
        @NotNull String title,
        String body) {
}
