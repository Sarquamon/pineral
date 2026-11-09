/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.response.openfoodfacts;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class OpenFoodFactsResponse {
  @JsonProperty("code")
  private String barcode;

  @JsonProperty("product")
  private OpenFoodFactsProductResponse product;

  @Override
  public String toString() {
    return "OpenFoodFactsResponse{" + "barcode='" + barcode + '\'' + ", product=" + product + '}';
  }
}
