package com.example.physics.controller;

import com.example.physics.model.Formula;
import com.example.physics.model.PhysicsField;
import com.example.physics.service.FormulaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/api")
public class FormulaController {
    private final FormulaService formulaService;

    public FormulaController(FormulaService formulaService) {
        this.formulaService = formulaService;
    }

    @GetMapping("/fields")
    public List<PhysicsField> listFields() {
        return Arrays.asList(PhysicsField.values());
    }

    @GetMapping("/formulas")
    public ResponseEntity<List<Formula>> listFormulas(@RequestParam(value = "field", required = false) String field) {
        if (field == null || field.isBlank()) {
            return ResponseEntity.ok(formulaService.getAllFormulas());
        }
        PhysicsField physicsField = parseField(field);
        if (physicsField == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.ok(formulaService.getFormulasByField(physicsField));
    }

    @GetMapping("/formulas/{field}")
    public ResponseEntity<List<Formula>> listFormulasByPath(@PathVariable("field") String field) {
        PhysicsField physicsField = parseField(field);
        if (physicsField == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.ok(formulaService.getFormulasByField(physicsField));
    }

    private PhysicsField parseField(String raw) {
        if (raw == null) {
            return null;
        }
        String normalized = raw.trim().toUpperCase(Locale.ROOT).replace('-', '_').replace(' ', '_');
        if (normalized.equals("QUANTUM")) {
            normalized = "QUANTUM_MECHANICS";
        }
        try {
            return PhysicsField.valueOf(normalized);
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }
} 