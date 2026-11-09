/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.exception;

import lombok.Getter;

@Getter
public abstract class AppException extends RuntimeException {

  private final ErrorCode errorCode;

  protected AppException(ErrorCode errorCode) {
    super(errorCode.getDefaultMessage());
    this.errorCode = errorCode;
  }

  protected AppException(ErrorCode errorCode, String message) {
    super(message);
    this.errorCode = errorCode;
  }
}
