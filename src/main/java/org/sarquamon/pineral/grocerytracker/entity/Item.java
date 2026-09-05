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
@Entity
@Table(name = "ITEM")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Item {
  @Id
  @Column(name = "ITEM_ID", updatable = false, nullable = false)
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JdbcTypeCode(SqlTypes.INTEGER)
  private Integer itemId;

  @Column(name = "ITEM_NAME", nullable = false)
  private String itemName;

  @Column(name = "BRAND", nullable = false)
  private String brand;

  @Column(name = "CATEGORY", nullable = false)
  private String category;

  @Column(name = "UNIT_OF_MEASURE", nullable = false)
  private String unitOfMeasure;

  @Column(name = "BARCODE")
  private String barcode;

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
