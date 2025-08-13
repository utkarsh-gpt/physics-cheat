package com.example.physics.service;

import com.example.physics.model.Formula;
import com.example.physics.model.PhysicsField;
import com.example.physics.repository.FormulaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FormulaService {
    private final FormulaRepository formulaRepository;

    public FormulaService(FormulaRepository formulaRepository) {
        this.formulaRepository = formulaRepository;
    }

    public List<Formula> getAllFormulas() {
        return formulaRepository.findAll();
    }

    public List<Formula> getFormulasByField(PhysicsField field) {
        return formulaRepository.findByField(field);
    }
} 