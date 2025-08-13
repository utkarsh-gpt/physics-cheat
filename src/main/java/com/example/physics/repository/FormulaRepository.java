package com.example.physics.repository;

import com.example.physics.model.Formula;
import com.example.physics.model.PhysicsField;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FormulaRepository extends JpaRepository<Formula, Long> {
    List<Formula> findByField(PhysicsField field);
} 