/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.shared.household.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "HOUSEHOLD_MEMBER")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class HouseholdMember {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "MEMBER_ID")
  private Integer memberId;

  @Column(name = "MEMBER_USERNAME", nullable = false, length = 100)
  private String memberUsername;

  @Column(name = "MEMBER_NAME", nullable = false, length = 100)
  private String memberName;

  @Column(name = "MEMBER_SURNAME", nullable = false, length = 100)
  private String memberSurname;

  @Column(name = "MEMBER_PWD", nullable = false, length = 255)
  private String memberPwd;

  @Column(name = "IS_ACTIVE", nullable = false, insertable = false)
  private Boolean isActive = true;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "HOUSEHOLD_ROLE_ID")
  private HouseholdRole role;

  @Column(name = "CREATED_AT", updatable = false, nullable = false, insertable = false)
  private OffsetDateTime createdAt;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "CREATED_BY")
  private HouseholdMember createdBy;

  @Column(name = "UPDATED_AT", nullable = false, insertable = false)
  private OffsetDateTime updatedAt;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "UPDATED_BY")
  private HouseholdMember updatedBy;
}
