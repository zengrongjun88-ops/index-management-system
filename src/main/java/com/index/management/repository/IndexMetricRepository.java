package com.index.management.repository;

import com.index.management.entity.IndexMetric;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IndexMetricRepository extends JpaRepository<IndexMetric, Long> {

    Optional<IndexMetric> findByCode(String code);

    boolean existsByCode(String code);

    List<IndexMetric> findByType(String type);

    List<IndexMetric> findByStatus(Integer status);

    List<IndexMetric> findByCategory(String category);

    @Query("SELECT i FROM IndexMetric i WHERE i.status = :status AND i.type = :type")
    List<IndexMetric> findByStatusAndType(@Param("status") Integer status, @Param("type") String type);

    @Query("SELECT i FROM IndexMetric i WHERE i.name LIKE %:keyword% OR i.code LIKE %:keyword%")
    Page<IndexMetric> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT i FROM IndexMetric i WHERE " +
           "(:name IS NULL OR i.name LIKE %:name%) AND " +
           "(:type IS NULL OR i.type = :type) AND " +
           "(:status IS NULL OR i.status = :status)")
    Page<IndexMetric> findByConditions(@Param("name") String name,
                                        @Param("type") String type,
                                        @Param("status") Integer status,
                                        Pageable pageable);

}
