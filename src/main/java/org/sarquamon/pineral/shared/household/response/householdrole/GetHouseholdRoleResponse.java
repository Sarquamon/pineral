package org.sarquamon.pineral.shared.household.response.householdrole;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class GetHouseholdRoleResponse {
  private Integer householdRoleId;
  private String householdRoleName;
}
