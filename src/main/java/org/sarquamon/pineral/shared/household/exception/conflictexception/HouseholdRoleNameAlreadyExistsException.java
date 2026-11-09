/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.exception.conflictexception;

import org.sarquamon.pineral.shared.exception.AppException;
import org.sarquamon.pineral.shared.household.exception.HouseholdErrorCode;

public class HouseholdRoleNameAlreadyExistsException extends AppException {

  public HouseholdRoleNameAlreadyExistsException(String householdRoleName) {
    super(
        HouseholdErrorCode.HOUSEHOLD_ROLE_ALREADY_EXISTS,
        "househol role not found with name: " + householdRoleName);
  }
}
