/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.service.mappers;

import org.sarquamon.pineral.grocerytracker.entity.StoreBrand;
import org.sarquamon.pineral.grocerytracker.request.storebrand.CreateStoreBrandRequest;
import org.sarquamon.pineral.grocerytracker.response.storebrand.CreateStoreBrandResponse;
import org.springframework.stereotype.Component;

@Component
public class StoreBrandMappers {

  public CreateStoreBrandResponse mapToCreateStoreResponse(StoreBrand storeBrand) {
    CreateStoreBrandResponse createStoreBrandResponse = new CreateStoreBrandResponse();

    createStoreBrandResponse.setStoreBrandId(storeBrand.getBrandId());
    createStoreBrandResponse.setStoreBrandName(storeBrand.getBrandName());

    return createStoreBrandResponse;
  }

  public StoreBrand mapToStoreEntity(CreateStoreBrandRequest createStoreBrandRequest) {
    StoreBrand storeBrand = new StoreBrand();

    storeBrand.setBrandName(createStoreBrandRequest.getStoreBrandName());

    return storeBrand;
  }
}
