/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.request.householdrole;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UpdateHouseholdRoleRequest {
  @NotNull(message = "Household role name is required") @NotBlank(message = "Household role name is required") private String newHouseholdRoleName;
}
