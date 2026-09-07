/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.service;

import jakarta.transaction.Transactional;
import java.net.URI;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.sarquamon.pineral.grocerytracker.constant.StoreChannel;
import org.sarquamon.pineral.grocerytracker.entity.Store;
import org.sarquamon.pineral.grocerytracker.repository.StoreRepository;
import org.sarquamon.pineral.grocerytracker.request.store.CreateStoreRequest;
import org.sarquamon.pineral.grocerytracker.response.store.CreateStoreResponse;
import org.sarquamon.pineral.grocerytracker.service.mappers.StoreMappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Slf4j
@Service
public class StoreService {

  private final StoreRepository storeRepository;
  private final StoreMappers storeMappers;

  @Autowired
  public StoreService(StoreRepository storeRepository, StoreMappers storeMappers) {
    this.storeRepository = storeRepository;
    this.storeMappers = storeMappers;
  }

  private Boolean storeAddressIsValid(CreateStoreRequest request) {

    boolean requiresAddress =
        request.getChannel().equals(StoreChannel.IN_STORE)
            || request.getChannel().equals(StoreChannel.BOTH);

    return !requiresAddress || request.getStoreAddress() != null;
  }

  @Transactional
  public ResponseEntity<?> createStore(CreateStoreRequest createStoreRequest) {

    if (!storeAddressIsValid(createStoreRequest)) {
      throw new BadRequestException(
          "Store address is required for "
              + StoreChannel.IN_STORE
              + " and "
              + StoreChannel.BOTH
              + " channels");
    }

    try {
      Store savedStore = storeRepository.save(storeMappers.mapToStoreEntity(createStoreRequest));

      CreateStoreResponse createStoreResponse = storeMappers.mapToCreateStoreResponse(savedStore);

      URI location =
          ServletUriComponentsBuilder.fromCurrentRequest()
              .path("/{id}")
              .buildAndExpand(savedStore.getStoreId())
              .toUri();

      return ResponseEntity.created(location).body(createStoreResponse);

    } catch (DataIntegrityViolationException ex) {
//      TODO: update this into a conflict exception
      String message = "Store already exists for the specified brand and address";
      log.error(message);
      throw new BadRequestException(message);
//      throw new ConflictException(message);
    }
  }
}
