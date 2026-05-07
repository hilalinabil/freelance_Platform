package com.example.vibecoder.repositories;

import com.example.vibecoder.entities.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillRepository extends JpaRepository<Skill, Long> {
}
