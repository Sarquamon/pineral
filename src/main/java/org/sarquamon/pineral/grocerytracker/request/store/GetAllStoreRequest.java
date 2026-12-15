/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.request.store;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class GetAllStoreRequest {
  @Min(value = 0, message = "Page index cannot be negative") private Integer page = 0;

  @Min(value = 5, message = "The minimum number of elements per page is 5") private Integer numberOfElementsPerPage = 10;

  private String sortBy = "storeId";

  private String sortDirection = "ASC";
}
