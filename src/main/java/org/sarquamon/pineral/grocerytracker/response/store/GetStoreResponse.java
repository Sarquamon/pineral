/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.response.store;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import org.sarquamon.pineral.grocerytracker.constant.StoreChannel;
import org.sarquamon.pineral.grocerytracker.entity.StoreAddress;
import org.sarquamon.pineral.grocerytracker.entity.StoreBrand;
import org.sarquamon.pineral.shared.household.entity.HouseholdMember;

@Setter
@Getter
public class GetStoreResponse {
  private Integer storeId;
  private StoreBrand storeBrand;
  private String storeLabel;
  private StoreAddress storeAddress;
  private StoreChannel storeChannel;
  private Boolean isActive;

  private HouseholdMember createdBy;
  private OffsetDateTime createdAt;
  private HouseholdMember updatedBy;
  private OffsetDateTime updatedAt;
}
