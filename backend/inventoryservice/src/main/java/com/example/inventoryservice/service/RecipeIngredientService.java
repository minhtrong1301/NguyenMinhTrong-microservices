package com.example.inventoryservice.service;

import com.example.inventoryservice.dto.RecipeIngredientRequest;
import com.example.inventoryservice.dto.RecipeIngredientResponse;
import com.example.inventoryservice.entity.Ingredient;
import com.example.inventoryservice.entity.RecipeIngredient;
import com.example.inventoryservice.repository.IngredientRepository;
import com.example.inventoryservice.repository.RecipeIngredientRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class RecipeIngredientService {

    private final RecipeIngredientRepository recipeIngredientRepository;
    private final IngredientRepository ingredientRepository;

    public RecipeIngredientService(
            RecipeIngredientRepository recipeIngredientRepository,
            IngredientRepository ingredientRepository) {

        this.recipeIngredientRepository = recipeIngredientRepository;
        this.ingredientRepository = ingredientRepository;
    }

    // Them nguyen lieu vao cong thuc cua mon
    @Transactional
    public RecipeIngredientResponse createRecipeIngredient(
            RecipeIngredientRequest request) {

        Ingredient ingredient = ingredientRepository.findById(request.ingredientId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Khong tim thay nguyen lieu"
                ));

        List<RecipeIngredient> existingRecipes =
                recipeIngredientRepository.findByMenuItemId(request.menuItemId());

        boolean alreadyExists = existingRecipes.stream()
                .anyMatch(recipe ->
                        recipe.getIngredient().getId().equals(request.ingredientId()));

        if (alreadyExists) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nguyen lieu da ton tai trong cong thuc nay"
            );
        }

        RecipeIngredient recipe = new RecipeIngredient(
                request.menuItemId(),
                ingredient,
                request.quantityRequired()
        );

        RecipeIngredient savedRecipe =
                recipeIngredientRepository.save(recipe);

        return convertToResponse(savedRecipe);
    }

    // Lay tat ca cong thuc
    @Transactional(readOnly = true)
    public List<RecipeIngredientResponse> getAllRecipes() {

        return recipeIngredientRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Lay cong thuc theo ID mon uong
    @Transactional(readOnly = true)
    public List<RecipeIngredientResponse> getRecipesByMenuItemId(Long menuItemId) {

        return recipeIngredientRepository.findByMenuItemId(menuItemId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Chuyen Entity thanh Response DTO
    private RecipeIngredientResponse convertToResponse(RecipeIngredient recipe) {

        Ingredient ingredient = recipe.getIngredient();

        return new RecipeIngredientResponse(
                recipe.getId(),
                recipe.getMenuItemId(),
                ingredient.getId(),
                ingredient.getName(),
                ingredient.getUnit(),
                recipe.getQuantityRequired()
        );
    }
}