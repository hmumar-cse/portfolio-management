package com.portfoliomanagement.repositories;

import com.portfoliomanagement.entities.Security;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SecurityRepository extends JpaRepository<Security, Long> {
}
