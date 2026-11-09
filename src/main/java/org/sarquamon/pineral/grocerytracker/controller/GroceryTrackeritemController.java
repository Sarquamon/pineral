/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.controller;

import lombok.extern.slf4j.Slf4j;
import org.sarquamon.pineral.grocerytracker.request.item.CreateItemByBarcodeRequest;
import org.sarquamon.pineral.grocerytracker.response.item.CreateItemResponse;
import org.sarquamon.pineral.grocerytracker.response.openfoodfacts.OpenFoodFactsResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@RestController
@RequestMapping("/api/v1/grocerytracker/item")
public class GroceryTrackerItemController {

  private RestClient openFoodFactsRestClient;
  private ObjectMapper mapper = new ObjectMapper();

  @Autowired
  public GroceryTrackerItemController(
      @Qualifier("openFoodFactApi") RestClient openFoodFactsRestClient) {
    this.openFoodFactsRestClient = openFoodFactsRestClient;
  }

  private OpenFoodFactsResponse getItemFromOpenFoodFacts(String barcode) {
    return openFoodFactsRestClient
        .get()
        .uri(uriBuilder -> uriBuilder.path("/api/v3.6/product/{barcode}").build(barcode))
        .retrieve()
        .body(OpenFoodFactsResponse.class);
  }

  @PostMapping
  public ResponseEntity<CreateItemResponse> createItem(
      @RequestBody CreateItemByBarcodeRequest request) {
    log.info("creating item: {}", request.getBarcode());

    try {
      OpenFoodFactsResponse openFoodFactsResponse = getItemFromOpenFoodFacts(request.getBarcode());

      log.info(openFoodFactsResponse.toString());

      CreateItemResponse response =
          new CreateItemResponse(
              openFoodFactsResponse.getBarcode(),
              openFoodFactsResponse.getProduct().getProductName(),
              openFoodFactsResponse.getProduct().getBrands());

      return ResponseEntity.ok(response);
    } catch (Exception e) {
      log.error("Error retrieving product for barcode {}", request.getBarcode(), e);

      return ResponseEntity.internalServerError().build();
    }
  }

  @GetMapping
  public String getItem(
      @RequestParam("barcode") String barcode,
      @RequestParam("store") String store,
      @RequestParam("storeSku") String storeSku) {
    if (barcode == null
        || barcode.isBlank() && store == null
        || store.isBlank() && storeSku == null
        || storeSku.isBlank()) {
      return "no information";
    }

    log.info("getting item {} from store {}", storeSku, store);
    return "getting item: " + storeSku + " from store:" + store;
  }

  @GetMapping("/{barcode}")
  public ResponseEntity<?> getItemByBarcode(@PathVariable String barcode) {
    try {
      if (barcode == null || barcode.isBlank()) {
        return ResponseEntity.badRequest().build();
      }

      // 1st get the item from local db
      // TODO: implement db search

      // if not found then search in openfoodfacts api
      log.info("Fetching data from openFoodFacts");
      OpenFoodFactsResponse openFoodFactsResponse = getItemFromOpenFoodFacts(barcode);

      log.info(openFoodFactsResponse.toString());

      CreateItemResponse response =
          new CreateItemResponse(
              openFoodFactsResponse.getBarcode(),
              openFoodFactsResponse.getProduct().getProductName(),
              openFoodFactsResponse.getProduct().getBrands());

      return ResponseEntity.ok(response);
    } catch (Exception e) {
      log.error("Error retrieving product for barcode {}", barcode, e);

      return ResponseEntity.internalServerError().build();
    }
  }
}
