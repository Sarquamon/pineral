/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.exception;

import org.sarquamon.pineral.shared.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public enum GroceryErrorCode implements ErrorCode {
  STORE_ALREADY_EXISTS(HttpStatus.CONFLICT, "Store already exists");
  // add more as needed

  private final HttpStatus httpStatus;
  private final String defaultMessage;

  GroceryErrorCode(HttpStatus httpStatus, String defaultMessage) {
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
