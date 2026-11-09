/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.response.householdrole;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class CreateHouseholdRoleResponse {
  private Integer householdRoleId;
  private String householdRoleName;
}
