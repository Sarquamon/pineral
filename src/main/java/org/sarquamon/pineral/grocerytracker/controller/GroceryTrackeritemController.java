package org.sarquamon.pineral.grocerytracker.controller;

import jakarta.websocket.server.PathParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/grocerytracker/item")
public class GroceryTrackeritemController {

  @Autowired
  public GroceryTrackeritemController(

  ) {

  }

  @PostMapping
  public void createItem() {
    log.info("creating item");
    return;
  }

  @GetMapping
  public String getItem(
      @RequestParam("barcode") String barcode,
      @RequestParam("store") String store,
      @RequestParam("storeSku") String storeSku
  ) {
    if(
        barcode == null || barcode.isBlank() &&
        store == null || store.isBlank() &&
        storeSku == null || storeSku.isBlank()
    ) {
      return "no information";
    }

    log.info("getting item {} from store {}", storeSku, store);
    return "getting item: " + storeSku + " from store:" + store;
  }

}
