/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.sarquamon.pineral.grocerytracker.request.storeaddress.CreateStoreAddressRequest;
import org.sarquamon.pineral.grocerytracker.request.storeaddress.GetAllStoreAddressRequest;
import org.sarquamon.pineral.grocerytracker.service.StoreAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/grocerytracker/store/address")
public class GroceryTrackerStoreAddressController {

  private final StoreAddressService storeAddressService;

  @Autowired
  public GroceryTrackerStoreAddressController(StoreAddressService storeAddressService) {
    this.storeAddressService = storeAddressService;
  }

  @PostMapping
  public ResponseEntity<?> createStoreAddress(
      @Valid @RequestBody CreateStoreAddressRequest request
      ) throws BadRequestException {
    return storeAddressService.createStoreAddress(request);
  }

  @GetMapping("/{storeBrandName}")
  public ResponseEntity<?> getAllStoreAddress(@RequestParam String storeBrandName)
      throws BadRequestException {
    return storeAddressService.getStoreAddress(storeBrandName);
  }

  @GetMapping("/all")
  public ResponseEntity<?> getAllStoreAddress(GetAllStoreAddressRequest request) throws BadRequestException {
    return storeAddressService.getAllStoreAddress(request);
  }
}
