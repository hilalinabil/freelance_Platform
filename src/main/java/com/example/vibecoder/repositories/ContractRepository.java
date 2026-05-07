package com.example.vibecoder.repositories;

import com.example.vibecoder.entities.Contract;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContractRepository extends JpaRepository<Contract, Long> {
}
