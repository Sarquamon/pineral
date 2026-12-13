/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.request.storeaddress;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class GetStoreAddressRequest {
  @NotBlank(message = "Store address label is required") private String storeLabel;
}
