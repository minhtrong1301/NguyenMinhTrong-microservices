package com.example.inventoryservice.controller;

import com.example.inventoryservice.dto.IngredientRequest;
import com.example.inventoryservice.dto.IngredientResponse;
import com.example.inventoryservice.service.IngredientService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredients")
public class IngredientController {

    private final IngredientService ingredientService;

    public IngredientController(IngredientService ingredientService) {
        this.ingredientService = ingredientService;
    }

    // Them nguyen lieu
    @PostMapping
    public ResponseEntity<IngredientResponse> createIngredient(
            @Valid @RequestBody IngredientRequest request) {

        IngredientResponse response =
                ingredientService.createIngredient(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Lay danh sach nguyen lieu
    @GetMapping
    public ResponseEntity<List<IngredientResponse>> getAllIngredients() {

        return ResponseEntity.ok(
                ingredientService.getAllIngredients()
        );
    }

    // Lay nguyen lieu theo ID
    @GetMapping("/{id}")
    public ResponseEntity<IngredientResponse> getIngredientById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                ingredientService.getIngredientById(id)
        );
    }
}