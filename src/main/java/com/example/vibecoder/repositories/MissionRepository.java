package com.example.vibecoder.repositories;

import com.example.vibecoder.entities.Mission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MissionRepository extends JpaRepository<Mission, Long > {

}
