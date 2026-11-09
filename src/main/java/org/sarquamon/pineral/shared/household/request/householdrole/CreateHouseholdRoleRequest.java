/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.request.householdrole;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateHouseholdRoleRequest {
  @NotBlank(message = "Household role name is required") private String householdRoleName;
}
