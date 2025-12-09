package org.example.parser.repository;

import org.example.parser.model.OfferEntity;
import org.example.parser.model.SupplierEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public interface SupplierRepository extends JpaRepository<SupplierEntity, Long> {
    Boolean existsByName(String name);
    Optional<SupplierEntity> findByName(String name);
}
