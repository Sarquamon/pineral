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
@Table(name = "STORE_ADDRESS")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class StoreAddress {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "ADDRESS_ID")
  private Integer addressId;

  @Column(name = "LABEL", nullable = false)
  private String label;

  @Column(name = "STREET", nullable = false)
  private String street;

  @Column(name = "CITY", nullable = false)
  private String city;

  @Column(name = "STATE")
  private String state;

  @Column(name = "POSTAL_CODE")
  private String postalCode;

  @Column(name = "METRO_AREA")
  private String metroArea;

  @Column(name = "COUNTRY")
  private String country;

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
