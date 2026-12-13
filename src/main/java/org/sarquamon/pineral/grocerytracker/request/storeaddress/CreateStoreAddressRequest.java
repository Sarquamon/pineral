/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.request.storeaddress;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class CreateStoreAddressRequest {

  @NotNull(message = "Store label is required") private String label;

  @NotNull(message = "Store street is required") private String street;

  @NotNull(message = "Store city is required") private String city;

  @NotNull(message = "Store state is required") private String state;

  @NotNull(message = "Store postal code is required") private String postalCode;

  @NotNull(message = "Store metro area is required") private String metroArea;

  @NotNull(message = "Store country is required") private String country;
}
