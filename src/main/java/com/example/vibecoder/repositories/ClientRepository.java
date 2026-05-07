package com.example.vibecoder.repositories;

import com.example.vibecoder.entities.actions.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client,Long> {
}
