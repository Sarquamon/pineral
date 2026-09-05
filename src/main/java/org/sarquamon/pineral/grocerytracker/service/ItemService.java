/* Piña Corporation (C)2026 */
package org.sarquamon.pineral.grocerytracker.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ItemService {

  @Autowired
  public ItemService() {}

  private String insertItemByBarcode(String barcode) {
    if (barcode == null || barcode.isBlank()) {
      return "";
    }

    return "";
  }
}
