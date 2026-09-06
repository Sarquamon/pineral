/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.request.storeitem;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Setter
@Getter
@AllArgsConstructor
public class CreateStoreItemRequest {

  @NotBlank(message = "Item barcode is required") private String barcode;

  @NotBlank(message = "Store is required") private Integer store;

  @NotBlank(message = "Store Item Sku is required") private String storeSku;
}
