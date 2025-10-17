package com.panin.mobile_banking.feature.file.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record FileRespone(
    @NotBlank String name,
    @NotNull Long size,
    @NotBlank String extension,
    @NotBlank String contentType,
    @NotBlank String uri
) {
    
}
