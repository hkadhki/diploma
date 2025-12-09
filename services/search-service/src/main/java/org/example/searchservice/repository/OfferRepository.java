package org.example.searchservice.repository;

import org.example.searchservice.model.OfferEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OfferRepository extends JpaRepository<OfferEntity, Long> {
    @Query(value = "SELECT * FROM offers ORDER BY RANDOM() LIMIT 5", nativeQuery = true)
    List<OfferEntity> findRandom5Offers();
}
