/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.exception;

import org.springframework.http.HttpStatus;

public interface ErrorCode {
  String name();

  //  String getMessageKey();
  HttpStatus getHttpStatus();

  String getDefaultMessage();
}
