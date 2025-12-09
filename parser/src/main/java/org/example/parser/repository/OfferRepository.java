package org.example.parser.repository;

import org.example.parser.model.OfferEntity;
import org.example.parser.model.SupplierEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OfferRepository extends JpaRepository<OfferEntity, Long> {
    Boolean existsByNameAndSupplier(String name, SupplierEntity supplier);
}
