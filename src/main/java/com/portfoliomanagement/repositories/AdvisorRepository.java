package com.portfoliomanagement.repositories;

import com.portfoliomanagement.entities.Advisor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdvisorRepository extends JpaRepository<Advisor, Long> {
}
