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
// @Table(name = "STORE_ITEM_PRICE")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class StoreItemPrice {

  //  @Id
  //  @GeneratedValue(strategy = GenerationType.IDENTITY)
  //  @Column(name = "PRICE_ID")
  private Integer priceId;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "STORE_ITEM_ID", nullable = false)
  private StoreItem storeItem;

  //  @Column(name = "REGULAR_PRICE", nullable = false)
  private BigDecimal regularPrice;

  //  @Column(name = "EFFECTIVE_FROM", nullable = false)
  private LocalDate effectiveFrom;

  //  @Column(name = "EFFECTIVE_TO")
  private LocalDate effectiveTo;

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
