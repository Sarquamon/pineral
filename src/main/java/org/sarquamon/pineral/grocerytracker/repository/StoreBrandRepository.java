/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.repository;

import java.util.Optional;
import org.sarquamon.pineral.grocerytracker.entity.StoreBrand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StoreBrandRepository extends JpaRepository<StoreBrand, Integer> {

  @Query(
      nativeQuery = true,
      value = """
      SELECT * FROM STORE_BRAND WHERE BRAND_NAME = :storeBrandName""")
  Optional<StoreBrand> findFirstStoreBrandByStoreBrandName(
      @Param("storeBrandName") String storeBrandName);

  //  Optional<StoreBrand> findStoreBrandByStoreBrandId(Integer storeId);
  //
  //  Optional<Store> findStoreByStoreName(String storeName);
  //
  //  Optional<Store> findStoreByStoreAddress(String storeAddress);
  //
  //  Optional<Store> findStoreByStoreChannel(String channel);
  //
  //  @Modifying
  //  @Query(
  //      nativeQuery = true,
  //      value =
  //          """
  //                    UPDATE STORE
  //                    SET IS_ACTIVE = FALSE
  //                    WHERE STORE_ID = :storeId
  //                    """)
  //  void deactivateStoreByStoreId(@Param("storeId") String storeId);
  //
  //  @Modifying
  //  @Query(
  //      nativeQuery = true,
  //      value =
  //          """
  //                    UPDATE STORE
  //                    SET IS_ACTIVE = FALSE
  //                    WHERE STORE_NAME = :storeName
  //                    """)
  //  void deactivateStoreByStoreName(@Param("storeName") String storeName);
}
