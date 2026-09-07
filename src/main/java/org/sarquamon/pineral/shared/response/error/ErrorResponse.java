/* Piña Corporation (C)2026 */
package org.sarquamon.pineral.shared.response.error;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

import java.time.Instant;

@Slf4j
@Setter
@Getter
public class ErrorResponse {
  private String code;

  private String message;

  private Instant timestamp;

  public ErrorResponse(String code, String message) {
    this.code = code;
    this.message = message;
    this.timestamp = Instant.now();
  }
}
