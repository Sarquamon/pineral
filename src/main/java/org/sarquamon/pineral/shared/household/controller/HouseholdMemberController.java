/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.controller;

import lombok.extern.slf4j.Slf4j;
import org.sarquamon.pineral.shared.household.request.householdmember.CreateHouseholdMemberRequest;
import org.sarquamon.pineral.shared.household.request.householdmember.GetAllHouseholdMemberRequest;
import org.sarquamon.pineral.shared.household.response.householdmember.GetHouseholdMemberResponse;
import org.sarquamon.pineral.shared.household.service.HouseholdMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/household/member")
public class HouseholdMemberController {

  private final HouseholdMemberService householdMemberService;

  @Autowired
  public HouseholdMemberController(HouseholdMemberService householdMemberService) {
    this.householdMemberService = householdMemberService;
  }

  @PostMapping
  public ResponseEntity<?> createHouseholdMember(
      @RequestBody CreateHouseholdMemberRequest request) {
    return householdMemberService.createHouseholdMember(request);
  }

  @GetMapping
  public ResponseEntity<GetHouseholdMemberResponse> getHouseholdMember(
      @RequestParam String username) {
    return householdMemberService.getHouseholdMember(username);
  }

  @GetMapping("/all")
  public ResponseEntity<Page<GetHouseholdMemberResponse>> getAllHouseholdMember(
      GetAllHouseholdMemberRequest request) {
    return householdMemberService.getAllHouseholdMembers(request);
  }
}
