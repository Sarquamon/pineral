/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.response.storebrand;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import org.sarquamon.pineral.shared.household.entity.HouseholdMember;

@Setter
@Getter
public class GetStoreBrandResponse {
  private Integer brandId;
  private String brandName;

  private HouseholdMember createdBy;
  private OffsetDateTime createdAt;
  private HouseholdMember updatedBy;
  private OffsetDateTime updatedAt;
}
