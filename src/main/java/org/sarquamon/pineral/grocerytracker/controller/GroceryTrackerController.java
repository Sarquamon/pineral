/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.controller;

import java.util.HashMap;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/grocerytracker")
public class GroceryTrackerController {

  @GetMapping("/healthz")
  public ResponseEntity<?> getHealth() {
    HashMap<String, String> response = new HashMap<String, String>();

    response.put("Healthy", "OK");

    return ResponseEntity.ok(response);
  }
}
