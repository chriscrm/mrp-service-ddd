package com.tecnointegrada.mrp.domain.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

@Data
@EqualsAndHashCode(callSuper = false)
public class CustomException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final Integer errorCode;
    private final String reason;

    public CustomException(Integer code, String reason, String message) {
        super(message);
        this.errorCode = code;
        this.reason = reason;
    }
}
