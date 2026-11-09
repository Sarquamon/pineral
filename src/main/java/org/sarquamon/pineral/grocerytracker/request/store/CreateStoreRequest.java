/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.request.store;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.sarquamon.pineral.grocerytracker.constant.StoreChannel;
import org.sarquamon.pineral.grocerytracker.entity.StoreAddress;
import org.sarquamon.pineral.grocerytracker.entity.StoreBrand;

@Slf4j
@Setter
@Getter
@AllArgsConstructor
public class CreateStoreRequest {

  @NotNull(message = "Store brand is required") private StoreBrand storeBrand;

  @NotBlank(message = "Store label is required") private String branchLabel;

  @NotNull(message = "Store channel is required") private StoreChannel channel;

  // this field can be null since we allow for online stores too which do not have a physical
  // location
  private StoreAddress storeAddress;

  @Override
  public String toString() {
    return "CreateStoreRequest{"
        + "storeBrand="
        + storeBrand
        + ", branchLabel='"
        + branchLabel
        + '\''
        + ", channel="
        + channel
        + ", storeAddress="
        + storeAddress
        + '}';
  }
}
