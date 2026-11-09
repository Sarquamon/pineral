/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/household/member")
public class HouseholdMemberController {

  @Autowired
  public HouseholdMemberController() {}
}
