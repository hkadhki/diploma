package org.example.parser.repository;

import org.example.parser.model.ConsumableEntity;
import org.example.parser.model.OfferEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ConsumableRepository extends JpaRepository<ConsumableEntity, Long> {
    Optional<ConsumableEntity> findByArticle(String article);
}
