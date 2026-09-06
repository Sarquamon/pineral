/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.sarquamon.pineral.shared.household.entity.HouseholdMember;

@Entity
@Table(name = "STORE")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Store {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "STORE_ID")
  private Integer storeId;

  @Column(name = "STORE_NAME", nullable = false)
  private String storeName;

  @Column(name = "STORE_ADDRESS")
  private String storeAddress;

  @Column(name = "CHANNEL", nullable = false)
  private String channel;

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
