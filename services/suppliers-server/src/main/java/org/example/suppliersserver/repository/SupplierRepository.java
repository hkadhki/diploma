package org.example.suppliersserver.repository;

import org.example.suppliersserver.dto.ResponseSuppliersAllDto;
import org.example.suppliersserver.model.SupplierEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SupplierRepository extends JpaRepository<SupplierEntity, Long> {
    Boolean existsByName(String name);

    @Query("""
       SELECT new org.example.suppliersserver.dto.ResponseSuppliersAllDto(
           s.id,
           s.name,
           COALESCE(r.name, 'Регион не указан'),
           COALESCE(s.description, 'Нет описания'),
           CAST(COALESCE(s.rating, 0.0) AS double),
           CAST(COALESCE(s.feedbackCount, 0) AS integer)
       )
       FROM SupplierEntity s
       LEFT JOIN s.region r
       ORDER BY COALESCE(s.rating, 0.0) DESC
       """)
    Page<ResponseSuppliersAllDto> findAllSuppliersWithRegion(Pageable pageable);
}
