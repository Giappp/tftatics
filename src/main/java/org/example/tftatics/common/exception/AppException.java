package org.example.tftatics.common.exception;

import lombok.Getter;
import org.example.tftatics.common.errors.ErrorCode;

@Getter
public class AppException extends RuntimeException {
    private final ErrorCode error;

    public AppException(ErrorCode error) {
        super(error.getKey());
        this.error = error;
    }
}
