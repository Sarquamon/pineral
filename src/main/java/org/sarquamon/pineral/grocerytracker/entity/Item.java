package org.sarquamon.pineral.grocerytracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Slf4j
@Entity
@Table(name = "ITEM")
@Setter
@Getter
@AllArgsConstructor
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

  @Column(name = "createdAt", updatable = false, nullable = false, insertable = false)
  private String createdAt;

  @Column(name = "createdBy", updatable = false, nullable = false, insertable = false)
  private Integer createdBy;

  @Column(name = "updatedAt", updatable = false, nullable = false, insertable = false)
  private String updatedAt;

  @Column(name = "updatedBy", updatable = false, nullable = false, insertable = false)
  private Integer updatedBy;
}
