package org.example.suppliersserver.repository;

import org.example.suppliersserver.dto.ResponseFeedbackDto;
import org.example.suppliersserver.model.FeedbackEntity;
import org.example.suppliersserver.model.SupplierEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface FeedbackRepository extends JpaRepository<FeedbackEntity, Long> {
    Boolean existsByWriterIdAndSupplier(UUID writerId, SupplierEntity supplier);


    @Query("""
           SELECT new org.example.suppliersserver.dto.ResponseFeedbackDto(
               f.id,
               f.rating,
               f.comment,
               f.writerName,
               f.writerId,
               f.updatedAt
           )
           FROM FeedbackEntity f
           WHERE f.supplier.id = :supplierId
           """)
    Page<ResponseFeedbackDto> findBySupplierId(@Param("supplierId") Long supplierId, Pageable pageable);
}
