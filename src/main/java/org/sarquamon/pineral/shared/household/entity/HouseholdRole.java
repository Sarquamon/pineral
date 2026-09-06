/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "HOUSEHOLD_ROLE")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class HouseholdRole {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "ROLE_ID")
  private Integer roleId;

  @Column(name = "ROLE_NAME", nullable = false, length = 50)
  private String roleName;
}
