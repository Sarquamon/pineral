/* Piña Corporation (C)2026 */
package org.sarquamon.pineral.shared.household.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Slf4j
@Setter
@Getter
@Table(name = "HOUSEHOLD_ROLE")
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class HouseholdRole {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JdbcTypeCode(SqlTypes.INTEGER)
  @Column(name = "ROLE_ID", updatable = false, nullable = false, insertable = false)
  private Integer roleId;

  @Column(name = "ROLE_NAME")
  private String roleName;
}
