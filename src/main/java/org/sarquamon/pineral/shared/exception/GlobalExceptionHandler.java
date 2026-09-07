package org.sarquamon.pineral.shared.exception;

import lombok.extern.slf4j.Slf4j;
import org.sarquamon.pineral.shared.response.error.ErrorResponse;
import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
    log.error("Unhandled exception", ex);

    ErrorResponse response =
        new ErrorResponse(
            GlobalErrorCode.INTERNAL_SERVER_ERROR.name(), "Unexpected internal server error");

    return ResponseEntity.internalServerError().body(response);
  }

  @ExceptionHandler(AppException.class)
  public ResponseEntity<ErrorResponse> handleAppException(AppException ex) {
    ErrorCode code = ex.getErrorCode();

    ErrorResponse response = new ErrorResponse(
        code.name(),
        ex.getMessage() != null ? ex.getMessage() : code.getDefaultMessage()
    );

    return ResponseEntity.status(code.getHttpStatus()).body(response);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {

    log.error("MethodArgumentNotValidException", ex);

    List<String> errors =
        ex.getBindingResult().getFieldErrors().stream()
            .map(error -> error.getField() + ": " + error.getDefaultMessage())
            .toList();

    return ResponseEntity.badRequest()
        .body(
            Map.of(
                "code",
                "VALIDATION_ERROR",
                "message",
                "Validation failed",
                "errors",
                errors,
                "timestamp",
                Instant.now()));
  }

  @ExceptionHandler(PropertyReferenceException.class)
  public ResponseEntity<ErrorResponse> handlePropertyReference(PropertyReferenceException ex) {
    log.error("PropertyReferenceException: Invalid sort field", ex);

    ErrorResponse response =
        new ErrorResponse(
            "INVALID_SORT_PARAMETER",
            "No such property '" + ex.getPropertyName() + "' exists for sorting.");

    return ResponseEntity.badRequest().body(response);
  }
}
