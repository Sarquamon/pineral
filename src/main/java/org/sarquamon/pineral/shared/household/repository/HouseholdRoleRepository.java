/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.repository;

import java.util.Optional;
import org.sarquamon.pineral.shared.household.entity.HouseholdRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface HouseholdRoleRepository extends JpaRepository<HouseholdRole, Integer> {

  @Query(
      nativeQuery = true,
      value = "SELECT DISTINCT * FROM HOUSEHOLD_ROLE A WHERE A.HOUSEHOLD_ROLE_NAME = :roleName")
  Optional<HouseholdRole> findFirstHouseholdRoleByHouseholdRoleName(String roleName);
}
