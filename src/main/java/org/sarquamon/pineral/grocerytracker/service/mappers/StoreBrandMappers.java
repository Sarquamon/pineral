/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.service.mappers;

import org.sarquamon.pineral.grocerytracker.entity.StoreBrand;
import org.sarquamon.pineral.grocerytracker.request.storebrand.CreateStoreBrandRequest;
import org.sarquamon.pineral.grocerytracker.response.storebrand.CreateStoreBrandResponse;
import org.sarquamon.pineral.grocerytracker.response.storebrand.GetStoreBrandResponse;
import org.springframework.stereotype.Component;

@Component
public class StoreBrandMappers {

  public GetStoreBrandResponse mapToGetStoreBrandResponse(StoreBrand storeBrand) {
    GetStoreBrandResponse getStoreBrandResponse = new GetStoreBrandResponse();

    getStoreBrandResponse.setBrandId(storeBrand.getBrandId());
    getStoreBrandResponse.setBrandName(storeBrand.getBrandName());

    getStoreBrandResponse.setCreatedAt(storeBrand.getCreatedAt());
    getStoreBrandResponse.setCreatedBy(storeBrand.getCreatedBy());

    getStoreBrandResponse.setUpdatedAt(storeBrand.getUpdatedAt());
    getStoreBrandResponse.setUpdatedBy(storeBrand.getUpdatedBy());

    return getStoreBrandResponse;
  }




}
