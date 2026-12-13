/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.response.storeaddress;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateStoreAddressResponse {
  private Integer addressId;
  private String label;
  private String street;
  private String city;
  private String state;
  private String postalCode;
  private String metroArea;
  private String country;
}
