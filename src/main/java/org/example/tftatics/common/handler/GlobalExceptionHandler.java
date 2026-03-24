package org.example.tftatics.common.handler;

import lombok.RequiredArgsConstructor;
import org.example.tftatics.common.api.ErrorResponse;
import org.example.tftatics.common.errors.ErrorCode;
import org.example.tftatics.common.exception.AppException;
import org.jspecify.annotations.NonNull;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.*;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
    private final MessageSource messageSource;

    @ExceptionHandler(AppException.class)
    public ResponseEntity<ErrorResponse<String>> handleAppException(AppException e) {
        String message = resolveMessage(e.getError());
        return ResponseEntity.status(e.getError().getHttpStatus())
                .body(ErrorResponse.buildError(message, e.getError().getCode()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse<Map<String, List<String>>>> handleValidationException(MethodArgumentNotValidException e) {
        Locale locale = LocaleContextHolder.getLocale();

        Map<String, List<String>> errors = getFieldErrors(e, locale);

        return ResponseEntity.status(ErrorCode.INVALID_PAYLOAD.getHttpStatus())
                .body(
                        ErrorResponse.buildError(
                                errors,
                                ErrorCode.INVALID_PAYLOAD.getCode()
                        )
                );
    }

    private @NonNull Map<String, List<String>> getFieldErrors(MethodArgumentNotValidException ex, Locale locale) {
        Map<String, List<String>> errors = new LinkedHashMap<>();

        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            String message = resolveFieldError(fieldError, locale);
            errors.computeIfAbsent(fieldError.getField(), key -> new ArrayList<>())
                    .add(message);
        }
        return errors;
    }

    private @NonNull String resolveFieldError(FieldError fieldError, Locale locale) {
        return messageSource.getMessage(
                fieldError,
                locale
        );
    }

    private String resolveMessage(ErrorCode errorCode) {
        return messageSource.getMessage(
                errorCode.getKey(),
                null,
                LocaleContextHolder.getLocale()
        );
    }
}
