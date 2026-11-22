/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.request.storebrand;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class GetStoreBrandRequest {
  @NotBlank(message = "Store brand name is required") private String storeBrandName;
}
