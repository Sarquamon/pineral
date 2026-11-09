/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.sarquamon.pineral.grocerytracker.constant.StoreChannel;
import org.sarquamon.pineral.shared.household.entity.HouseholdMember;

// @Entity
// @Table(name = "STORE")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Store {

  //  @Id
  //  @GeneratedValue(strategy = GenerationType.IDENTITY)
  //  @Column(name = "STORE_ID")
  private Integer storeId;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "BRAND_ID")
  private StoreBrand storeBrand;

  //  @Column(name = "STORE_LABEL", nullable = false)
  private String storeLabel;

  //  @ManyToOne(fetch = FetchType.LAZY)
  //  @JoinColumn(name = "ADDRESS_ID")
  private StoreAddress storeAddress;

  //  @Column(name = "CHANNEL", nullable = false)
  private StoreChannel channel;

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
