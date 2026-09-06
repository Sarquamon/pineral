/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.request.store;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Setter
@Getter
@AllArgsConstructor
public class CreateStoreRequest {

  @NotBlank(message = "Store name is required") private Integer storeName;

  @NotBlank(message = "Store Address is required") private String storeAddress;

  @NotBlank(message = "Store channel is required") private String channel;
}
