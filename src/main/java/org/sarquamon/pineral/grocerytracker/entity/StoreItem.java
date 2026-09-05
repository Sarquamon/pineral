/* Piña Corporation (C)2026 */
package org.sarquamon.pineral.grocerytracker.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.sarquamon.pineral.shared.household.entity.HouseholdMember;

@Slf4j
@Setter
@Getter
@Entity
@Table(
    name = "STORE_ITEM",
    uniqueConstraints = {
      @UniqueConstraint(
          name = "UQ_STORE_ITEM",
          columnNames = {"STORE_ID", "ITEM_ID"})
    })
@AllArgsConstructor
@NoArgsConstructor
public class StoreItem {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JdbcTypeCode(SqlTypes.INTEGER)
  @Column(name = "STORE_ITEM_ID", updatable = false, nullable = false, insertable = false)
  private Integer storeItemId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "STORE_ID", nullable = false)
  private Store store;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "ITEM_ID", nullable = false)
  private Item item;

  @Column(name = "STORE_SKU", updatable = false, nullable = false)
  private String storeSku;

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
