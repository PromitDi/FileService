package com.secure.dto;

import java.time.LocalDate;
import java.util.UUID;

public record FileResponseDto(
        UUID fileid,
        String fileName,
        String fileType,
        Long fileSize,
        LocalDate createdDate
) {
}
