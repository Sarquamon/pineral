/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.repository;

import java.util.Optional;
import org.sarquamon.pineral.grocerytracker.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StoreRepository extends JpaRepository<Store, Integer> {

  Optional<Store> findStoreByStoreId(Integer storeId);

  Optional<Store> findStoreByStoreName(String storeName);

  Optional<Store> findStoreByStoreAddress(String storeAddress);

  Optional<Store> findStoreByStoreChannel(String channel);

  @Modifying
  @Query(
      nativeQuery = true,
      value =
          """
                    UPDATE STORE
                    SET IS_ACTIVE = FALSE
                    WHERE STORE_ID = :storeId
                    """)
  void deactivateStoreByStoreId(@Param("storeId") String storeId);

  @Modifying
  @Query(
      nativeQuery = true,
      value =
          """
                    UPDATE STORE
                    SET IS_ACTIVE = FALSE
                    WHERE STORE_NAME = :storeName
                    """)
  void deactivateStoreByStoreName(@Param("storeName") String storeName);
}
