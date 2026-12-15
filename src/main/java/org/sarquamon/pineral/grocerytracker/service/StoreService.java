/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.sarquamon.pineral.grocerytracker.constant.StoreChannel;
import org.sarquamon.pineral.grocerytracker.entity.Store;
import org.sarquamon.pineral.grocerytracker.repository.StoreRepository;
import org.sarquamon.pineral.grocerytracker.request.store.CreateStoreRequest;
import org.sarquamon.pineral.grocerytracker.request.store.GetAllStoreRequest;
import org.sarquamon.pineral.grocerytracker.response.store.GetStoreResponse;
import org.sarquamon.pineral.grocerytracker.service.mappers.StoreMappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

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

  public GetStoreResponse mapToGetStoreResponse(Store store) {
    GetStoreResponse getStoreResponse = new GetStoreResponse();

    getStoreResponse.setStoreId(store.getStoreId());
    getStoreResponse.setStoreBrand(store.getStoreBrand());
    getStoreResponse.setStoreLabel(store.getStoreLabel());
    getStoreResponse.setStoreAddress(store.getStoreAddress());
    getStoreResponse.setStoreChannel(store.getChannel());
    getStoreResponse.setIsActive(store.getIsActive());

    getStoreResponse.setCreatedAt(store.getCreatedAt());
    getStoreResponse.setCreatedBy(store.getCreatedBy());
    getStoreResponse.setUpdatedAt(store.getUpdatedAt());
    getStoreResponse.setUpdatedBy(store.getUpdatedBy());

    return getStoreResponse;
  }

  private Boolean storeAddressIsValid(CreateStoreRequest request) {

    boolean requiresAddress =
        request.getChannel().equals(StoreChannel.IN_STORE)
            || request.getChannel().equals(StoreChannel.BOTH);

    return !requiresAddress || request.getStoreAddress() != null;
  }

  @Transactional
  public ResponseEntity<?> createStore(CreateStoreRequest createStoreRequest)
      throws BadRequestException {

    log.info(createStoreRequest.toString());

    //    if (!storeAddressIsValid(createStoreRequest)) {
    //      throw new BadRequestException(
    //          "Store address is required for "
    //              + StoreChannel.IN_STORE
    //              + " and "
    //              + StoreChannel.BOTH
    //              + " channels");
    //    }

    try {
      //      Store savedStore =
      // storeRepository.save(storeMappers.mapToStoreEntity(createStoreRequest));

      //      CreateStoreResponse createStoreResponse =
      // storeMappers.mapToCreateStoreResponse(savedStore);
      //
      //      URI location =
      //          ServletUriComponentsBuilder.fromCurrentRequest()
      //              .path("/{id}")
      //              .buildAndExpand(savedStore.getStoreId())
      //              .toUri();

      //      return ResponseEntity.created(location).body(createStoreResponse);

      return ResponseEntity.ok().build();

    } catch (DataIntegrityViolationException ex) {
      //      TODO: update this into a conflict exception
      String message = "Store already exists for the specified brand and address";
      log.error(message);
      throw new BadRequestException(message);
      //      throw new ConflictException(message);
    }
  }

  public ResponseEntity<Page<GetStoreResponse>> getAllStore(GetAllStoreRequest request) {
    try {
      log.info("Getting all stores");

      Sort.Direction direction =
          Sort.Direction.fromString(request.getSortDirection().toUpperCase());

      Sort sort = Sort.by(direction, request.getSortBy());

      Pageable pageable =
          PageRequest.of(
              request.getPage(), Math.max(request.getNumberOfElementsPerPage(), 5), sort);

      Page<Store> storePage = storeRepository.findAll(pageable);

      Page<GetStoreResponse> responsePage = storePage.map(this::mapToGetStoreResponse);

      return ResponseEntity.ok(responsePage);
    } catch (Exception e) {
      return ResponseEntity.internalServerError().build();
    }
  }
}
