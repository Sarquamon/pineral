/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.sarquamon.pineral.shared.household.entity.HouseholdMember;

// @Entity
// @Table(name = "PURCHASE")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Purchase {

  //  @Id
  //  @GeneratedValue(strategy = GenerationType.IDENTITY)
  //  @Column(name = "PURCHASE_ID")
  private Integer purchaseId;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "STORE_ID")
  private Store store;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "MEMBER_ID")
  private HouseholdMember member;

  //  @Column(name = "PURCHASE_DATE", nullable = false)
  private LocalDate purchaseDate;

  //  @Column(name = "PAYMENT_TYPE", nullable = false)
  private String paymentType;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "CARD_ID")
  private PaymentCard card;

  //  @Column(name = "NOTES")
  private String notes;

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
