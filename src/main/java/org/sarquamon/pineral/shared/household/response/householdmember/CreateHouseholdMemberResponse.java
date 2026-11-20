/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.response.householdmember;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import org.sarquamon.pineral.shared.household.entity.HouseholdMember;

@Setter
@Getter
public class CreateHouseholdMemberResponse {
  private Integer householdMemberId;
  private String householdMemberUsername;
  private String householdMemberName;
  private String householdMemberSurname;
  private String isActive;
  private Integer householdRoleId;

  private OffsetDateTime createdAt;
  private HouseholdMember createdBy;

  private OffsetDateTime updatedAt;
  private HouseholdMember updatedBy;
}
