/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.sarquamon.pineral.grocerytracker.entity.StoreBrand;
import org.sarquamon.pineral.grocerytracker.repository.StoreBrandRepository;
import org.sarquamon.pineral.grocerytracker.request.storebrand.CreateStoreBrandRequest;
import org.sarquamon.pineral.grocerytracker.request.storebrand.GetAllStoreBrandRequest;
import org.sarquamon.pineral.grocerytracker.response.storebrand.CreateStoreBrandResponse;
import org.sarquamon.pineral.grocerytracker.response.storebrand.GetStoreBrandResponse;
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

import java.net.URI;
import java.util.Optional;

@Slf4j
@Service
public class StoreBrandService {

  private final StoreBrandRepository storeBrandRepository;
  private final StoreBrandMappers storeBrandMappers;

  @Autowired
  public StoreBrandService(
      StoreBrandRepository storeBrandRepository, StoreBrandMappers storeBrandMappers) {
    this.storeBrandRepository = storeBrandRepository;
    this.storeBrandMappers = storeBrandMappers;
  }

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

  public CreateStoreBrandResponse mapToCreateStoreBrandResponse(StoreBrand storeBrand) {
    CreateStoreBrandResponse createStoreBrandResponse = new CreateStoreBrandResponse();

    createStoreBrandResponse.setStoreBrandId(storeBrand.getBrandId());
    createStoreBrandResponse.setStoreBrandName(storeBrand.getBrandName());

    return createStoreBrandResponse;
  }

  public StoreBrand mapToStoreBrandEntity(CreateStoreBrandRequest createStoreBrandRequest) {
    StoreBrand storeBrand = new StoreBrand();

    storeBrand.setBrandName(createStoreBrandRequest.getStoreBrandName());

    return storeBrand;
  }



  @Transactional
  public ResponseEntity<?> createStoreBrand(CreateStoreBrandRequest createStoreBrandRequest)
      throws BadRequestException {

    log.info(createStoreBrandRequest.toString());

    try {
            StoreBrand savedStoreBrand =
       storeBrandRepository.save(mapToStoreBrandEntity(createStoreBrandRequest));

            CreateStoreBrandResponse createStoreBrandResponse = mapToCreateStoreBrandResponse(savedStoreBrand);

            URI location =
                ServletUriComponentsBuilder.fromCurrentRequest()
                    .path("/{brandId}")
                    .buildAndExpand(savedStoreBrand.getBrandId())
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

  public ResponseEntity<GetStoreBrandResponse> getStoreBrand(String storeBrandName) {
    log.info("Getting storeBrand: {}", storeBrandName);

    Optional<StoreBrand> fetchedStoreBrandName =
        storeBrandRepository.findFirstStoreBrandByStoreBrandName(storeBrandName);

    if (fetchedStoreBrandName.isEmpty()) {
      return ResponseEntity.notFound().build();
    }

    GetStoreBrandResponse mappedStoreBrand =
        mapToGetStoreBrandResponse(fetchedStoreBrandName.get());

    return ResponseEntity.ok().body(mappedStoreBrand);
  }

  public ResponseEntity<Page<GetStoreBrandResponse>> getAllStoreBrands(
      GetAllStoreBrandRequest request) {
    try {
      log.info("Getting all store brands");

      Sort.Direction direction =
          Sort.Direction.fromString(request.getSortDirection().toUpperCase());

      Sort sort = Sort.by(direction, request.getSortBy());

      Pageable pageable =
          PageRequest.of(
              request.getPage(), Math.max(request.getNumberOfElementsPerPage(), 5), sort);

      Page<StoreBrand> storeBrandPage = storeBrandRepository.findAll(pageable);

      Page<GetStoreBrandResponse> responsePage =
          storeBrandPage.map(this::mapToGetStoreBrandResponse);

      return ResponseEntity.ok(responsePage);
    } catch (Exception e) {
      return ResponseEntity.internalServerError().build();
    }
  }
}
