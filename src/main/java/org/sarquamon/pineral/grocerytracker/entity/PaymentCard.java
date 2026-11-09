/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.sarquamon.pineral.shared.household.entity.HouseholdMember;

// @Entity
// @Table(
//    name = "PAYMENT_CARD",
//    uniqueConstraints = {
//      @UniqueConstraint(
//          name = "UQ_CARD_NICKNAME_LAST_FOUR",
//          columnNames = {"CARD_NICKNAME", "LAST_FOUR"})
//    })
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentCard {

  //  @Id
  //  @GeneratedValue(strategy = GenerationType.IDENTITY)
  //  @Column(name = "CARD_ID")
  private Integer cardId;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "MEMBER_ID")
  private HouseholdMember member;

  //  @Column(name = "CARD_NICKNAME", nullable = false)
  private String cardNickname;

  //  @Column(name = "LAST_FOUR", nullable = false, length = 4)
  private String lastFour;

  //  @Column(name = "CARD_TYPE", nullable = false)
  private String cardType; // CREDIT | DEBIT

  //  @Column(name = "NETWORK")
  private String network;

  //  @Column(name = "IS_ACTIVE", nullable = false)
  private Boolean isActive;

  //  @Column(name = "CREATED_AT", updatable = false, nullable = false, insertable = false)
  private OffsetDateTime createdAt;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "CREATED_BY")
  private HouseholdMember createdBy;

  //  @Column(name = "UPDATED_AT", nullable = false, insertable = false)
  private OffsetDateTime updatedAt;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "UPDATED_BY")
  private HouseholdMember updatedBy;
}
