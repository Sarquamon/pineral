/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.sarquamon.pineral.shared.household.entity.HouseholdMember;

@Setter
@Getter
// @Entity
// @Table(name = "PURCHASE_ITEM_EXPIRATION")
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseItemExpiration {

  public enum ExpirationStatus {
    ACTIVE,
    CONSUMED,
    DISCARDED
  }

  //  @Id
  //  @GeneratedValue(strategy = GenerationType.IDENTITY)
  //  @Column(name = "EXPIRATION_ID")
  private Integer expirationId;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "PURCHASE_ITEM_ID", nullable = false)
  private PurchaseItem purchaseItem;

  //  @Column(name = "QUANTITY", nullable = false)
  private BigDecimal quantity;

  //  @Column(name = "EXPIRATION_DATE", nullable = false)
  private LocalDate expirationDate;

  //  @Enumerated(EnumType.STRING)
  //  @Column(name = "STATUS", nullable = false)
  private ExpirationStatus status;

  //  @Column(name = "RESOLVED_AT")
  private OffsetDateTime resolvedAt;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "RESOLVED_BY")
  private HouseholdMember resolvedBy;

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
