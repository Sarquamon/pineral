/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.repository;

import java.util.Optional;
import org.sarquamon.pineral.shared.household.entity.HouseholdMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface HouseholdMemberRepository extends JpaRepository<HouseholdMember, Integer> {

  @Query(
      nativeQuery = true,
      value = "SELECT DISTINCT * FROM HOUSEHOLD_MEMBER A WHERE A.MEMBER_USERNAME = :username")
  Optional<HouseholdMember> findFirstHouseholdMemberByHouseholdUsername(String username);
}
