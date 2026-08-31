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
@Table(name = "STORE")
@Setter
@Getter
@AllArgsConstructor
public class Store {
  @Id
  @Column(name = "STORE_ID", updatable = false, nullable = false)
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JdbcTypeCode(SqlTypes.INTEGER)
  private Integer storeId;

  @Column(name = "STORE_NAME", nullable = false)
  private String storeName;

  @Column(name = "STORE_ADDRESS", nullable = false)
  private String storeAddress;

  @Column(name = "CHANNEL", nullable = false)
  private String channel;

  @Column(name = "createdAt", updatable = false, nullable = false, insertable = false)
  private String createdAt;

  @Column(name = "createdBy", updatable = false, nullable = false, insertable = false)
  private Integer createdBy;

  @Column(name = "updatedAt", updatable = false, nullable = false, insertable = false)
  private String updatedAt;

  @Column(name = "updatedBy", updatable = false, nullable = false, insertable = false)
  private Integer updatedBy;
}
