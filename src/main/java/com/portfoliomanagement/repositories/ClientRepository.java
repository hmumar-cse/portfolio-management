package com.portfoliomanagement.repositories;

import com.portfoliomanagement.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
