package org.example.userservice.repositories;

import org.example.userservice.model.ResultSearchEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResultSearchRepository extends JpaRepository<ResultSearchEntity, Long> {
}
