/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.response.store;

import lombok.Getter;
import lombok.Setter;
import org.sarquamon.pineral.grocerytracker.constant.StoreChannel;
import org.sarquamon.pineral.grocerytracker.entity.StoreAddress;
import org.sarquamon.pineral.grocerytracker.entity.StoreBrand;

@Setter
@Getter
public class CreateStoreResponse {
  private Integer storeId;

  private StoreBrand storeBrand;

  private String storeLabel;

  private StoreAddress storeAddress;

  private StoreChannel channel;

  private Boolean isActive;
}
