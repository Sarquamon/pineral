/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "HOUSEHOLD_ROLE")
@Setter
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class HouseholdRole {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "HOUSEHOLD_ROLE_ID")
  private Integer householdRoleId;

  @Column(name = "HOUSEHOLD_ROLE_NAME", nullable = false, length = 50)
  private String householdRoleName;


  public HouseholdRole(String householdRoleName) {
    this.householdRoleName = householdRoleName;
  }
}
