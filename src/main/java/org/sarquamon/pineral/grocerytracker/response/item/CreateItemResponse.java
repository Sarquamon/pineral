/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.response.item;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CreateItemResponse {
  private String barcode;
  private String productName;
  private String brands;
}
