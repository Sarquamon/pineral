/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.request.householdmember;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateHouseholdMemberRequest {
  @NotBlank(message = "Household member username is required") private String householdMemberUsername;

  @NotBlank(message = "Household member name is required") private String householdMemberName;

  @NotBlank(message = "Household member surname is required") private String householdMemberSurname;

  @NotBlank(message = "Household member password is required") private String householdMemberPwd;

  private Integer householdRoleId = 1;
}
