/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.service.mappers;

import org.sarquamon.pineral.grocerytracker.constant.StoreChannel;
import org.sarquamon.pineral.grocerytracker.entity.Store;
import org.sarquamon.pineral.grocerytracker.request.store.CreateStoreRequest;
import org.sarquamon.pineral.grocerytracker.response.store.CreateStoreResponse;
import org.springframework.stereotype.Component;

@Component
public class StoreMappers {

  public CreateStoreResponse mapToCreateStoreResponse(Store store) {
    CreateStoreResponse createStoreResponse = new CreateStoreResponse();

    createStoreResponse.setStoreId(store.getStoreId());
    createStoreResponse.setStoreBrand(store.getStoreBrand());
    createStoreResponse.setStoreLabel(store.getStoreLabel());
    createStoreResponse.setStoreAddress(store.getStoreAddress());
    createStoreResponse.setChannel(store.getChannel());
    createStoreResponse.setIsActive(store.getIsActive());

    return createStoreResponse;
  }

  public Store mapToStoreEntity(CreateStoreRequest createStoreRequest) {
    Store store = new Store();

    store.setStoreBrand(createStoreRequest.getStoreBrand());
    store.setStoreLabel(createStoreRequest.getBranchLabel());
    store.setChannel(createStoreRequest.getChannel());
    store.setStoreAddress(createStoreRequest.getStoreAddress());

    if (store.getChannel() == StoreChannel.ONLINE) {
      store.setStoreAddress(null);
    }

    return store;
  }
}
