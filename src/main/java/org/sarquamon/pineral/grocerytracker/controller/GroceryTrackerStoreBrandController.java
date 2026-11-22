/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.controller;

import jakarta.validation.Valid;
import org.apache.coyote.BadRequestException;
import org.sarquamon.pineral.grocerytracker.request.storebrand.CreateStoreBrandRequest;
import org.sarquamon.pineral.grocerytracker.request.storebrand.GetAllStoreBrandRequest;
import org.sarquamon.pineral.grocerytracker.request.storebrand.GetStoreBrandRequest;
import org.sarquamon.pineral.grocerytracker.service.StoreBrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/grocerytracker/store/brand")
public class GroceryTrackerStoreBrandController {

  private final StoreBrandService storeBrandService;

  @Autowired
  public GroceryTrackerStoreBrandController(StoreBrandService storeBrandService) {
    this.storeBrandService = storeBrandService;
  }

  @PostMapping
  public ResponseEntity<?> createStoreBrand(
      @Valid @RequestBody CreateStoreBrandRequest createStoreBrandRequest)
      throws BadRequestException {
    return storeBrandService.createStoreBrand(createStoreBrandRequest);
  }

  @GetMapping
  public ResponseEntity<?> getStoreBrand(@RequestParam String store) {
    return storeBrandService.getStoreBrand(store);
  }

  @GetMapping("/all")
  public ResponseEntity<?> getAllStoreBrands(GetAllStoreBrandRequest request) {
    return storeBrandService.getAllStoreBrands(request);
  }
}
