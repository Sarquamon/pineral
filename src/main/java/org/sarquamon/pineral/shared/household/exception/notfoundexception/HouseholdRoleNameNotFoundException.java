package org.sarquamon.pineral.shared.household.exception.notfoundexception;

import lombok.extern.slf4j.Slf4j;
import org.sarquamon.pineral.shared.exception.AppException;
import org.sarquamon.pineral.shared.household.exception.HouseholdErrorCode;

public class HouseholdRoleNameNotFoundException extends AppException {

  public HouseholdRoleNameNotFoundException(String householdRoleName) {
    super(HouseholdErrorCode.HOUSEHOLD_ROLE_NOT_FOUND, "househol role not found with name: " + householdRoleName);
  }
}
