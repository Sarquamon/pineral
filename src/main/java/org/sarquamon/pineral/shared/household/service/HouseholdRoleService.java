/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.service;

import jakarta.transaction.Transactional;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.sarquamon.pineral.shared.household.entity.HouseholdRole;
import org.sarquamon.pineral.shared.household.exception.conflictexception.HouseholdRoleNameAlreadyExistsException;
import org.sarquamon.pineral.shared.household.exception.notfoundexception.HouseholdRoleNameNotFoundException;
import org.sarquamon.pineral.shared.household.repository.HouseholdRoleRepository;
import org.sarquamon.pineral.shared.household.request.householdrole.GetAllHouseholdRoleRequest;
import org.sarquamon.pineral.shared.household.request.householdrole.UpdateHouseholdRoleRequest;
import org.sarquamon.pineral.shared.household.response.householdrole.CreateHouseholdRoleResponse;
import org.sarquamon.pineral.shared.household.response.householdrole.GetHouseholdRoleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Slf4j
@Service
public class HouseholdRoleService {

  private final HouseholdRoleRepository householdRoleRepository;

  @Autowired
  public HouseholdRoleService(HouseholdRoleRepository householdRoleRepository) {
    this.householdRoleRepository = householdRoleRepository;
  }

  //  Builders

  public GetHouseholdRoleResponse mapToGetHouseholdRoleResponse(HouseholdRole householdRole) {
    GetHouseholdRoleResponse getHouseholdRoleResponse = new GetHouseholdRoleResponse();

    getHouseholdRoleResponse.setHouseholdRoleId(householdRole.getHouseholdRoleId());
    getHouseholdRoleResponse.setHouseholdRoleName(householdRole.getHouseholdRoleName());

    return getHouseholdRoleResponse;
  }

  @Transactional
  public ResponseEntity<?> createHouseholdRole(String roleName) {
    if (getHouseholdRole(roleName).getStatusCode().is2xxSuccessful()) {
      return ResponseEntity.status(HttpStatus.CONFLICT)
          .body(Map.of("message", "Role already exists"));
    }

    log.info("creating roleName");
    HouseholdRole householdRole = new HouseholdRole(roleName);
    HouseholdRole savedHouseholdRole = householdRoleRepository.save(householdRole);

    CreateHouseholdRoleResponse createHouseholdRoleResponse =
        CreateHouseholdRoleResponse.builder()
            .householdRoleId(savedHouseholdRole.getHouseholdRoleId())
            .householdRoleName(savedHouseholdRole.getHouseholdRoleName())
            .build();

    URI location =
        ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{roleName}")
            .buildAndExpand(savedHouseholdRole.getHouseholdRoleId())
            .toUri();

    return ResponseEntity.created(location).body(createHouseholdRoleResponse);
  }

  public ResponseEntity<?> getHouseholdRole(String householdRoleName) {
    log.info("Getting roleName: {}", householdRoleName);

    Optional<HouseholdRole> fetchedHouseholdRole =
        householdRoleRepository.findFirstHouseholdRoleByHouseholdRoleName(householdRoleName);

    if (fetchedHouseholdRole.isEmpty()) {
      return ResponseEntity.notFound().build();
    }

    GetHouseholdRoleResponse mappedHouseholdRole =
        mapToGetHouseholdRoleResponse(fetchedHouseholdRole.get());

    return ResponseEntity.ok().body(mappedHouseholdRole);
  }

  public ResponseEntity<Page<GetHouseholdRoleResponse>> getAllHouseholdRoles(
      GetAllHouseholdRoleRequest request) {
    log.info("Getting all roleNames");

    Direction direction = Sort.Direction.fromString(request.getSortDirection().toUpperCase());

    Sort sort = Sort.by(direction, request.getSortBy());

    Pageable pageable =
        PageRequest.of(request.getPage(), Math.max(request.getNumberOfElementsPerPage(), 5), sort);

    Page<HouseholdRole> householdRolePage = householdRoleRepository.findAll(pageable);

    Page<GetHouseholdRoleResponse> responsePage =
        householdRolePage.map(this::mapToGetHouseholdRoleResponse);

    return ResponseEntity.ok(responsePage);
  }

  @Transactional
  public ResponseEntity<?> changeHouseholdRole(
      Integer householdRoleId, UpdateHouseholdRoleRequest request) {
    log.info(
        "Updating householdRoleId: {} to: {}", householdRoleId, request.getNewHouseholdRoleName());
    if (householdRoleId == null) {
      return ResponseEntity.badRequest().build();
    }

    HouseholdRole householdRole =
        householdRoleRepository
            .findById(householdRoleId)
            .orElseThrow(() -> new HouseholdRoleNameNotFoundException(householdRoleId.toString()));

    boolean hasChanges = false;

    if (request.getNewHouseholdRoleName() != null
        && !request.getNewHouseholdRoleName().equals(householdRole.getHouseholdRoleName())) {
      if (getHouseholdRole(request.getNewHouseholdRoleName()).getStatusCode().is2xxSuccessful()) {
        throw new HouseholdRoleNameAlreadyExistsException(request.getNewHouseholdRoleName());
      }
      householdRole.setHouseholdRoleName(request.getNewHouseholdRoleName());
      hasChanges = true;
    }

    if (!hasChanges) {
      return ResponseEntity.ok(mapToGetHouseholdRoleResponse(householdRole));
    }

    HouseholdRole updatedUser = householdRoleRepository.save(householdRole);

    return ResponseEntity.ok(mapToGetHouseholdRoleResponse(updatedUser));
  }

  //  TODO: Implement these last 2 endpoints. Have to check for db table for "isActive"

  @Transactional
  public ResponseEntity<?> logicDeleteHouseholdRole(String roleName) {
    log.info("Deleting roleName: {}", roleName);
    log.info("Endpoint is not yet active");

    HashMap<String, String> response = new HashMap<>();
    response.put("message", "Endpoint is disabled");
    response.put("roleName", roleName);

    return ResponseEntity.ok().body(response);
  }

  // DANGER ZONE!

  @Transactional
  public ResponseEntity<?> vanishHouseholdRole(Integer householdRoleId, String confirmation) {
    if (confirmation.equalsIgnoreCase("n")) {
      log.info("Confirmation was denied");
      return ResponseEntity.ok().body(new HashMap<>().put("message", "endpoint is disabled"));
    }

    log.info("Vanishing householdRole: {}", householdRoleId);

    return ResponseEntity.ok().body(new HashMap<>().put("message", "endpoint is disabled"));
  }
}
