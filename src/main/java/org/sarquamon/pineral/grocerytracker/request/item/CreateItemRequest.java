/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.request.item;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Setter
@Getter
@AllArgsConstructor
public class CreateItemRequest {

  @NotBlank(message = "Item name is required") private String itemName;

  @NotBlank(message = "Item brand is required") private String brand;

  @NotBlank(message = "Item category is required") private String category;

  @NotBlank(message = "Item unit is required") private String unitOfMeasure;

  @NotBlank(message = "Item barcode is required") private String barcode;

  @NotBlank(message = "Store is required") private Integer store;

  @NotBlank(message = "Store Item Sku is required") private String storeSku;
}
