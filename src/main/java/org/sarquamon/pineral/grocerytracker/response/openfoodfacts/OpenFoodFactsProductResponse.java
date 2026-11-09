/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.response.openfoodfacts;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class OpenFoodFactsProductResponse {

  @JsonProperty("code")
  private String barcode;

  @JsonProperty("product_name")
  private String productName;

  @JsonProperty("brands")
  private String brands;

  @Override
  public String toString() {
    return "OpenFoodFactProductResponse{"
        + "barcode='"
        + barcode
        + '\''
        + ", product_name='"
        + productName
        + '\''
        + ", brands='"
        + brands
        + '\''
        + '}';
  }
}
