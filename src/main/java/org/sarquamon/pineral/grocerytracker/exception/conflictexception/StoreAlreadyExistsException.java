/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.exception.conflictexception;

import lombok.extern.slf4j.Slf4j;
import org.sarquamon.pineral.grocerytracker.exception.GroceryErrorCode;
import org.sarquamon.pineral.shared.exception.AppException;

@Slf4j
public class StoreAlreadyExistsException extends AppException {

  public StoreAlreadyExistsException() {
    super(GroceryErrorCode.STORE_ALREADY_EXISTS, "Store alredy exists");
  }
}
