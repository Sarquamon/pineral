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

// @Entity
// @Table(name = "STORE_ITEM_PROMOTION")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class StoreItemPromotion {

  //  @Id
  //  @GeneratedValue(strategy = GenerationType.IDENTITY)
  //  @Column(name = "PROMO_ID")
  private Integer promoId;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "STORE_ITEM_ID", nullable = false)
  private StoreItem storeItem;

  //  @Column(name = "PROMO_NAME")
  private String promoName;

  //  @Column(name = "PROMO_PRICE", nullable = false)
  private BigDecimal promoPrice;

  //  @Column(name = "START_DATE", nullable = false)
  private LocalDate startDate;

  //  @Column(name = "END_DATE", nullable = false)
  private LocalDate endDate;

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
