/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.request.storebrand;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Setter
@Getter
@AllArgsConstructor
public class CreateStoreBrandRequest {

  @NotNull(message = "Store brand name is required") private String storeBrandName;

  @Override
  public String toString() {
    return "CreateStoreBrandRequest{" + "storeBrand='" + storeBrandName + '\'' + '}';
  }
}
