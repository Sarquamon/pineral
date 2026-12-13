/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.service;

import jakarta.transaction.Transactional;
import java.net.URI;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.sarquamon.pineral.grocerytracker.entity.StoreAddress;
import org.sarquamon.pineral.grocerytracker.repository.StoreAddressRepository;
import org.sarquamon.pineral.grocerytracker.request.storeaddress.CreateStoreAddressRequest;
import org.sarquamon.pineral.grocerytracker.request.storeaddress.GetAllStoreAddressRequest;
import org.sarquamon.pineral.grocerytracker.request.storebrand.GetAllStoreBrandRequest;
import org.sarquamon.pineral.grocerytracker.response.storeaddress.CreateStoreAddressResponse;
import org.sarquamon.pineral.grocerytracker.response.storeaddress.GetStoreAddressResponse;
import org.sarquamon.pineral.grocerytracker.service.mappers.StoreBrandMappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Slf4j
@Service
public class StoreAddressService {

  private final StoreAddressRepository storeAddressRepository;
  private final StoreBrandMappers storeBrandMappers;

  @Autowired
  public StoreAddressService(
      StoreAddressRepository storeAddressRepository, StoreBrandMappers storeBrandMappers) {
    this.storeAddressRepository = storeAddressRepository;
    this.storeBrandMappers = storeBrandMappers;
  }

  public GetStoreAddressResponse mapToGetStoreAddressResponse(StoreAddress storeAddress) {
    GetStoreAddressResponse getStoreAddressResponse = new GetStoreAddressResponse();

    getStoreAddressResponse.setAddressId(storeAddress.getAddressId());
    getStoreAddressResponse.setLabel(storeAddress.getLabel());
    getStoreAddressResponse.setStreet(storeAddress.getStreet());
    getStoreAddressResponse.setCity(storeAddress.getCity());
    getStoreAddressResponse.setState(storeAddress.getState());
    getStoreAddressResponse.setPostalCode(storeAddress.getPostalCode());
    getStoreAddressResponse.setMetroArea(storeAddress.getMetroArea());
    getStoreAddressResponse.setCountry(storeAddress.getCountry());

    return getStoreAddressResponse;
  }

  public CreateStoreAddressResponse mapToCreateStoreAddress(StoreAddress createStoreBrandRequest) {
    CreateStoreAddressResponse createStoreAddressResponse = new CreateStoreAddressResponse();

    createStoreAddressResponse.setLabel(createStoreBrandRequest.getLabel());
    createStoreAddressResponse.setStreet(createStoreBrandRequest.getStreet());
    createStoreAddressResponse.setCity(createStoreBrandRequest.getCity());
    createStoreAddressResponse.setState(createStoreBrandRequest.getState());
    createStoreAddressResponse.setPostalCode(createStoreBrandRequest.getPostalCode());
    createStoreAddressResponse.setMetroArea(createStoreBrandRequest.getMetroArea());
    createStoreAddressResponse.setCountry(createStoreBrandRequest.getCountry());

    return createStoreAddressResponse;
  }

  public StoreAddress mapToStoreAddressEntity(CreateStoreAddressRequest createStoreAddressRequest) {
    StoreAddress storeAddress = new StoreAddress();

    storeAddress.setLabel(createStoreAddressRequest.getLabel());
    storeAddress.setStreet(createStoreAddressRequest.getStreet());
    storeAddress.setCity(createStoreAddressRequest.getCity());
    storeAddress.setState(createStoreAddressRequest.getState());
    storeAddress.setPostalCode(createStoreAddressRequest.getPostalCode());
    storeAddress.setMetroArea(createStoreAddressRequest.getMetroArea());
    storeAddress.setCountry(createStoreAddressRequest.getCountry());

    return storeAddress;
  }

  @Transactional
  public ResponseEntity<?> createStoreAddress(CreateStoreAddressRequest createStoreAddressRequest)
      throws BadRequestException {

    log.info(createStoreAddressRequest.toString());

    try {
      StoreAddress savedStoreAddress =
          storeAddressRepository.save(mapToStoreAddressEntity(createStoreAddressRequest));

      CreateStoreAddressResponse createStoreBrandResponse =
          mapToCreateStoreAddress(savedStoreAddress);

      URI location =
          ServletUriComponentsBuilder.fromCurrentRequest()
              .path("/{addressId}")
              .buildAndExpand(savedStoreAddress.getAddressId())
              .toUri();

      return ResponseEntity.created(location).body(createStoreBrandResponse);

    } catch (DataIntegrityViolationException ex) {
      //      TODO: update this into a conflict exception
      String message = "Store brand already exists";
      log.error(message);
      throw new BadRequestException(message);
      //      throw new ConflictException(message);
    }
  }

  public ResponseEntity<GetStoreAddressResponse> getStoreAddress(String storeBrandName) {
    log.info("Getting storeBrand: {}", storeBrandName);

    Optional<StoreAddress> fetchedStoreAddress =
        storeAddressRepository.findFirstStoreAddressByStoreAddressName(storeBrandName);

    if (fetchedStoreAddress.isEmpty()) {
      return ResponseEntity.notFound().build();
    }

    GetStoreAddressResponse mappedStoreBrand =
        mapToGetStoreAddressResponse(fetchedStoreAddress.get());

    return ResponseEntity.ok().body(mappedStoreBrand);
  }

  public ResponseEntity<Page<GetStoreAddressResponse>> getAllStoreAddress(
      GetAllStoreAddressRequest request) {
    try {
      log.info("Getting all store address");

      Sort.Direction direction =
          Sort.Direction.fromString(request.getSortDirection().toUpperCase());

      Sort sort = Sort.by(direction, request.getSortBy());

      Pageable pageable =
          PageRequest.of(
              request.getPage(), Math.max(request.getNumberOfElementsPerPage(), 5), sort);

      Page<StoreAddress> storeBrandPage = storeAddressRepository.findAll(pageable);

      Page<GetStoreAddressResponse> responsePage =
          storeBrandPage.map(this::mapToGetStoreAddressResponse);

      return ResponseEntity.ok(responsePage);
    } catch (Exception e) {
      log.error("Error {}", e.getMessage());
      return ResponseEntity.internalServerError().build();
    }
  }
}
