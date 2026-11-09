/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.sarquamon.pineral.shared.household.entity.HouseholdMember;

@Setter
@Getter
// @Entity
// @Table(name = "PURCHASE_ITEM")
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseItem {
  //
  //  @Id
  //  @GeneratedValue(strategy = GenerationType.IDENTITY)
  //  @Column(name = "PURCHASE_ITEM_ID")
  private Integer purchaseItemId;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "PURCHASE_ID", nullable = false)
  private Purchase purchase;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "STORE_ITEM_ID", nullable = false)
  private StoreItem storeItem;

  //  @Column(name = "QUANTITY", nullable = false)
  private BigDecimal quantity;

  //  @Column(name = "UNIT_PRICE_PAID", nullable = false)
  private BigDecimal unitPricePaid;

  //  @Column(name = "LINE_TOTAL", nullable = false, insertable = false, updatable = false)
  private BigDecimal lineTotal;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "PROMO_ID")
  private StoreItemPromotion promo;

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
