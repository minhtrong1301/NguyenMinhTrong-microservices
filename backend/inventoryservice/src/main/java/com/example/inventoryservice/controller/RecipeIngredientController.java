package com.example.inventoryservice.controller;

import com.example.inventoryservice.dto.RecipeIngredientRequest;
import com.example.inventoryservice.dto.RecipeIngredientResponse;
import com.example.inventoryservice.service.RecipeIngredientService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipe-ingredients")
public class RecipeIngredientController {

    private final RecipeIngredientService recipeIngredientService;

    public RecipeIngredientController(
            RecipeIngredientService recipeIngredientService) {
        this.recipeIngredientService = recipeIngredientService;
    }

    // Them nguyen lieu vao cong thuc
    @PostMapping
    public ResponseEntity<RecipeIngredientResponse> createRecipeIngredient(
            @Valid @RequestBody RecipeIngredientRequest request) {

        RecipeIngredientResponse response =
                recipeIngredientService.createRecipeIngredient(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Lay tat ca cong thuc
    @GetMapping
    public ResponseEntity<List<RecipeIngredientResponse>> getAllRecipes() {

        return ResponseEntity.ok(
                recipeIngredientService.getAllRecipes()
        );
    }

    // Lay cong thuc theo ID mon uong
    @GetMapping("/menu-item/{menuItemId}")
    public ResponseEntity<List<RecipeIngredientResponse>> getRecipesByMenuItemId(
            @PathVariable Long menuItemId) {

        return ResponseEntity.ok(
                recipeIngredientService.getRecipesByMenuItemId(menuItemId)
        );
    }
}