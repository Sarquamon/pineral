/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.exception;

import org.sarquamon.pineral.shared.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public enum HouseholdErrorCode implements ErrorCode {
  HOUSEHOLD_ROLE_ALREADY_EXISTS(HttpStatus.CONFLICT, "Household role already exists"),
  HOUSEHOLD_ROLE_NOT_FOUND(HttpStatus.NOT_FOUND, "Household role was not found");
  // add more as needed

  private final HttpStatus httpStatus;
  private final String defaultMessage;

  HouseholdErrorCode(HttpStatus httpStatus, String defaultMessage) {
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
