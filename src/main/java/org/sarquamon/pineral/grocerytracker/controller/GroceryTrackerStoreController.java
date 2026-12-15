/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.sarquamon.pineral.grocerytracker.request.store.CreateStoreRequest;
import org.sarquamon.pineral.grocerytracker.request.store.GetAllStoreRequest;
import org.sarquamon.pineral.grocerytracker.service.StoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/grocerytracker/store")
public class GroceryTrackerStoreController {

  private final StoreService storeService;

  @Autowired
  public GroceryTrackerStoreController(StoreService storeService) {
    this.storeService = storeService;
  }

  @PostMapping
  public ResponseEntity<?> createStore(@Valid @RequestBody CreateStoreRequest createStoreRequest)
      throws BadRequestException {
    return storeService.createStore(createStoreRequest);
  }

  @GetMapping("/all")
  public ResponseEntity<?> getAllStore(GetAllStoreRequest getAllStoreRequest)
      throws BadRequestException {
    return storeService.getAllStore(getAllStoreRequest);
  }
}
