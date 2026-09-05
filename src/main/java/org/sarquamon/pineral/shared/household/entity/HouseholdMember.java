/* Piña Corporation (C)2026 */
package org.sarquamon.pineral.shared.household.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Slf4j
@Entity
@Table(name = "HOUSEHOLD_MEMBER")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class HouseholdMember {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JdbcTypeCode(SqlTypes.INTEGER)
  @Column(name = "MEMBER_ID", updatable = false, nullable = false, insertable = false)
  private Integer memberId;

  @Column(name = "MEMBER_NAME")
  private String memberName;

  @Column(name = "MEMBER_SURNAME")
  private String memberSurname;

  @Column(name = "MEMBER_PWD")
  private String memberPwd;

  @Column(name = "IS_ACTIVE")
  private Boolean isActive;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "ROLE_ID", nullable = false)
  private HouseholdRole householdRoleId;

  @Column(name = "CREATED_AT", updatable = false, nullable = false, insertable = false)
  private OffsetDateTime createdAt;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "CREATED_BY")
  private HouseholdMember createdBy;

  @Column(name = "UPDATED_AT", updatable = false, nullable = false, insertable = false)
  private OffsetDateTime updatedAt;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "UPDATED_BY")
  private HouseholdMember updatedBy;
}
