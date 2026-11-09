/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.sarquamon.pineral.shared.household.request.householdrole.CreateHouseholdRoleRequest;
import org.sarquamon.pineral.shared.household.request.householdrole.GetAllHouseholdRoleRequest;
import org.sarquamon.pineral.shared.household.request.householdrole.UpdateHouseholdRoleRequest;
import org.sarquamon.pineral.shared.household.service.HouseholdRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/household/role")
public class HouseholdRoleController {

  private final HouseholdRoleService householdRoleService;

  @Autowired
  public HouseholdRoleController(HouseholdRoleService householdRoleService) {
    this.householdRoleService = householdRoleService;
  }

  @PostMapping
  public ResponseEntity<?> createHouseholdRole(
      @RequestBody @Valid CreateHouseholdRoleRequest householdRoleRequest
  ) {
    return householdRoleService.createHouseholdRole(householdRoleRequest.getHouseholdRoleName());
  }

  @GetMapping("/search/role")
  public ResponseEntity<?> getHouseholdRole(@RequestParam String roleName) {
    return householdRoleService.getHouseholdRole(roleName);
  }

  @GetMapping("/allRoles")
  public ResponseEntity<?> getHouseholdRole(@Valid GetAllHouseholdRoleRequest getAllHouseholdRoleRequest) {
    return householdRoleService.getAllHouseholdRoles(getAllHouseholdRoleRequest);
  }

  @PatchMapping("/{householdRoleId}")
  public ResponseEntity<?> updateHouseholdRole(
      @PathVariable Integer householdRoleId, @Valid @RequestBody UpdateHouseholdRoleRequest request) {
    return householdRoleService.changeHouseholdRole(householdRoleId, request);
  }

  @DeleteMapping("/{householdRoleId}")
  public ResponseEntity<?> logicDeleteHouseholdRole(@PathVariable String householdRoleId) {
    return householdRoleService.logicDeleteHouseholdRole(householdRoleId);
  }

  @DeleteMapping("/vanish/{householdRoleId}/{confirmation}")
  public ResponseEntity<?> vanishHouseholdRole(
      @PathVariable Integer householdRoleId, @PathVariable String confirmation
  ) {
    return householdRoleService.vanishHouseholdRole(householdRoleId, confirmation);
  }
}
