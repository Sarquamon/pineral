/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.sarquamon.pineral.grocerytracker.request.storebrand.CreateStoreBrandRequest;
import org.sarquamon.pineral.grocerytracker.service.mappers.StoreBrandMappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class StoreBrandService {

  //  private final StoreRepository storeRepository;
  private final StoreBrandMappers storeBrandMappers;

  @Autowired
  public StoreBrandService(
      /*StoreBrandRepository storeBrandRepository,*/ StoreBrandMappers storeBrandMappers) {
    //    this.storeBrandRepository = storeBrandRepository;
    this.storeBrandMappers = storeBrandMappers;
  }

  @Transactional
  public ResponseEntity<?> createStoreBrand(CreateStoreBrandRequest createStoreBrandRequest)
      throws BadRequestException {

    log.info(createStoreBrandRequest.toString());

    try {
      //      StoreBrand savedStoreBrand =
      // storeBrandRepository.save(storeBrandMappers.mapToStoreBrandEntity(createStoreBrandRequest));

      //      CreateStoreBrandResponse createStoreBrandResponse =
      // storeBrandMappers.mapToCreateStoreBrandResponse(savedStoreBrand);
      //
      //      URI location =
      //          ServletUriComponentsBuilder.fromCurrentRequest()
      //              .path("/{id}")
      //              .buildAndExpand(savedStoreBrand.getBrandId())
      //              .toUri();

      //      return ResponseEntity.created(location).body(createStoreResponse);

      return ResponseEntity.ok().build();

    } catch (DataIntegrityViolationException ex) {
      //      TODO: update this into a conflict exception
      String message = "Store brand already exists";
      log.error(message);
      throw new BadRequestException(message);
      //      throw new ConflictException(message);
    }
  }

  public ResponseEntity<?> getAllStoreBrands() throws BadRequestException {
    try {
      // fetch all store brands

      return ResponseEntity.ok().build();
    } catch (Exception e) {
      return ResponseEntity.internalServerError().build();
    }
  }
}
