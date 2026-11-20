/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import java.net.URI;
import java.util.HashMap;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.sarquamon.pineral.shared.household.entity.HouseholdMember;
import org.sarquamon.pineral.shared.household.repository.HouseholdMemberRepository;
import org.sarquamon.pineral.shared.household.repository.HouseholdRoleRepository;
import org.sarquamon.pineral.shared.household.request.householdmember.CreateHouseholdMemberRequest;
import org.sarquamon.pineral.shared.household.request.householdmember.GetAllHouseholdMemberRequest;
import org.sarquamon.pineral.shared.household.response.householdmember.CreateHouseholdMemberResponse;
import org.sarquamon.pineral.shared.household.response.householdmember.GetHouseholdMemberResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Slf4j
@Service
public class HouseholdMemberService {

  private final HouseholdMemberRepository householdMemberRepository;
  private final HouseholdRoleRepository householdRoleRepository;
  private final PasswordEncoder passwordEncoder;

  @Autowired
  public HouseholdMemberService(
      HouseholdMemberRepository householdMemberRepository,
      HouseholdRoleRepository householdRoleRepository,
      PasswordEncoder passwordEncoder) {
    this.householdMemberRepository = householdMemberRepository;
    this.householdRoleRepository = householdRoleRepository;
    this.passwordEncoder = passwordEncoder;
  }

  //  Builders

  public GetHouseholdMemberResponse mapToGetHouseholdMemberResponse(
      HouseholdMember householdMember) {
    GetHouseholdMemberResponse getHouseholdMemberResponse = new GetHouseholdMemberResponse();

    getHouseholdMemberResponse.setHouseholdMemberId(householdMember.getMemberId());
    getHouseholdMemberResponse.setHouseholdMemberUsername(householdMember.getMemberUsername());
    getHouseholdMemberResponse.setHouseholdMemberName(householdMember.getMemberName());
    getHouseholdMemberResponse.setHouseholdMemberSurname(householdMember.getMemberSurname());
    getHouseholdMemberResponse.setHouseholdRoleId(householdMember.getRole().getHouseholdRoleId());

    getHouseholdMemberResponse.setCreatedAt(householdMember.getCreatedAt());
    getHouseholdMemberResponse.setCreatedBy(householdMember.getCreatedBy());

    getHouseholdMemberResponse.setUpdatedAt(householdMember.getUpdatedAt());
    getHouseholdMemberResponse.setUpdatedBy(householdMember.getUpdatedBy());

    return getHouseholdMemberResponse;
  }

  public CreateHouseholdMemberResponse mapToCreateHouseholdMemberResponse(
      HouseholdMember householdMember) {
    CreateHouseholdMemberResponse getHouseholdMemberResponse = new CreateHouseholdMemberResponse();

    getHouseholdMemberResponse.setHouseholdMemberId(householdMember.getMemberId());
    getHouseholdMemberResponse.setHouseholdMemberUsername(householdMember.getMemberUsername());
    getHouseholdMemberResponse.setHouseholdMemberName(householdMember.getMemberName());
    getHouseholdMemberResponse.setHouseholdMemberSurname(householdMember.getMemberSurname());
    getHouseholdMemberResponse.setHouseholdRoleId(householdMember.getRole().getHouseholdRoleId());

    getHouseholdMemberResponse.setCreatedAt(householdMember.getCreatedAt());
    getHouseholdMemberResponse.setCreatedBy(householdMember.getCreatedBy());

    getHouseholdMemberResponse.setUpdatedAt(householdMember.getUpdatedAt());
    getHouseholdMemberResponse.setUpdatedBy(householdMember.getUpdatedBy());

    return getHouseholdMemberResponse;
  }

  private HouseholdMember mapToEntity(CreateHouseholdMemberRequest request) {
    HouseholdMember householdMember = new HouseholdMember();

    householdMember.setMemberUsername(request.getHouseholdMemberUsername());
    householdMember.setMemberName(request.getHouseholdMemberName());
    householdMember.setMemberSurname(request.getHouseholdMemberSurname());
    householdMember.setMemberPwd(passwordEncoder.encode(request.getHouseholdMemberPwd()));
    householdMember.setRole(
        householdRoleRepository
            .findById(request.getHouseholdRoleId())
            .orElseThrow(() -> new EntityNotFoundException("Household role not found")));

    return householdMember;
  }

  @Transactional
  public ResponseEntity<?> createHouseholdMember(CreateHouseholdMemberRequest request) {
    //    if
    // (getHouseholdMember(request.getHouseholdMemberUsername()).getStatusCode().is2xxSuccessful())
    // {
    //      return ResponseEntity.status(HttpStatus.CONFLICT)
    //          .body(Map.of("message", "Role already exists"));
    //    }

    log.info("creating member");
    HouseholdMember savedHouseholdRole = householdMemberRepository.save(mapToEntity(request));

    CreateHouseholdMemberResponse createHouseholdMemberResponse =
        mapToCreateHouseholdMemberResponse(savedHouseholdRole);

    URI location =
        ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{username}")
            .buildAndExpand(savedHouseholdRole.getMemberUsername())
            .toUri();

    return ResponseEntity.created(location).body(createHouseholdMemberResponse);
  }

  public ResponseEntity<GetHouseholdMemberResponse> getHouseholdMember(String householdUsername) {
    log.info("Getting householdUsername: {}", householdUsername);

    Optional<HouseholdMember> fetchedHouseholdUsername =
        householdMemberRepository.findFirstHouseholdMemberByHouseholdUsername(householdUsername);

    if (fetchedHouseholdUsername.isEmpty()) {
      return ResponseEntity.notFound().build();
    }

    GetHouseholdMemberResponse mappedHouseholdRole =
        mapToGetHouseholdMemberResponse(fetchedHouseholdUsername.get());

    return ResponseEntity.ok().body(mappedHouseholdRole);
  }

  public ResponseEntity<Page<GetHouseholdMemberResponse>> getAllHouseholdMembers(
      GetAllHouseholdMemberRequest request) {
    log.info("Getting all householdMembers");

    Direction direction = Direction.fromString(request.getSortDirection().toUpperCase());

    Sort sort = Sort.by(direction, request.getSortBy());

    Pageable pageable =
        PageRequest.of(request.getPage(), Math.max(request.getNumberOfElementsPerPage(), 5), sort);

    Page<HouseholdMember> householdMemberPage = householdMemberRepository.findAll(pageable);

    Page<GetHouseholdMemberResponse> responsePage =
        householdMemberPage.map(this::mapToGetHouseholdMemberResponse);

    return ResponseEntity.ok(responsePage);
  }

  //
  //  @Transactional
  //  public ResponseEntity<?> changeHouseholdRole(
  //      Integer householdRoleId, UpdateHouseholdRoleRequest request) {
  //    log.info(
  //        "Updating householdRoleId: {} to: {}", householdRoleId,
  // request.getNewHouseholdRoleName());
  //    if (householdRoleId == null) {
  //      return ResponseEntity.badRequest().build();
  //    }
  //
  //    HouseholdRole householdRole =
  //        householdMemberRepository
  //            .findById(householdRoleId)
  //            .orElseThrow(() -> new
  // HouseholdRoleNameNotFoundException(householdRoleId.toString()));
  //
  //    boolean hasChanges = false;
  //
  //    if (request.getNewHouseholdRoleName() != null
  //        && !request.getNewHouseholdRoleName().equals(householdRole.getHouseholdRoleName())) {
  //      if
  // (getHouseholdMember(request.getNewHouseholdRoleName()).getStatusCode().is2xxSuccessful()) {
  //        throw new HouseholdRoleNameAlreadyExistsException(request.getNewHouseholdRoleName());
  //      }
  //      householdRole.setHouseholdRoleName(request.getNewHouseholdRoleName());
  //      hasChanges = true;
  //    }
  //
  //    if (!hasChanges) {
  //      return ResponseEntity.ok(mapToGetHouseholdMemberResponse(householdRole));
  //    }
  //
  //    HouseholdRole updatedUser = householdMemberRepository.save(householdRole);
  //
  //    return ResponseEntity.ok(mapToGetHouseholdMemberResponse(updatedUser));
  //  }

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
