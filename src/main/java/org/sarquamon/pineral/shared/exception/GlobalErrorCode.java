/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.exception;

import org.springframework.http.HttpStatus;

public enum GlobalErrorCode implements ErrorCode {
  //  USER_NOT_FOUND(HttpStatus.NOT_FOUND, "User not found"),
  //  USERNAME_TAKEN(HttpStatus.CONFLICT, "Username already taken"),
  //  EMAIL_ALREADY_EXISTS(HttpStatus.CONFLICT, "Email already exists"),
  VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "Validation failed"),
  INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected internal server error");
  //  WRONG_PASSWORD(HttpStatus.UNAUTHORIZED, "Wrong password");

  private final HttpStatus httpStatus;
  private final String defaultMessage;

  GlobalErrorCode(HttpStatus httpStatus, String defaultMessage) {
    this.httpStatus = httpStatus;
    this.defaultMessage = defaultMessage;
  }

  @Override
  public HttpStatus getHttpStatus() {
    return httpStatus;
  }

  @Override
  public String getDefaultMessage() {
    return defaultMessage;
  }
}
