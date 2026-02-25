package com.tecnointegrada.mrp.domain.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
    private Integer code;
    private String reason;
    private String message;

    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}
