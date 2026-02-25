package com.example.demo4.apps.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record NoteRequestDto(
        @NotNull @Size(min = 3) String title,
        String body) {
}
