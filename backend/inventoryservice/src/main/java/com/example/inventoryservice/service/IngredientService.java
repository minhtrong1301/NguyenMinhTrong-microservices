package com.example.inventoryservice.service;

import com.example.inventoryservice.dto.IngredientRequest;
import com.example.inventoryservice.dto.IngredientResponse;
import com.example.inventoryservice.entity.Ingredient;
import com.example.inventoryservice.repository.IngredientRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class IngredientService {

    private final IngredientRepository ingredientRepository;

    public IngredientService(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    // Them nguyen lieu moi
    @Transactional
    public IngredientResponse createIngredient(IngredientRequest request) {

        if (ingredientRepository.existsByName(request.name())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nguyen lieu da ton tai"
            );
        }

        Ingredient ingredient = new Ingredient(
                request.name(),
                request.unit(),
                request.quantityInStock(),
                BigDecimal.ZERO
        );

        Ingredient savedIngredient = ingredientRepository.save(ingredient);

        return convertToResponse(savedIngredient);
    }

    // Lay danh sach nguyen lieu
    @Transactional(readOnly = true)
    public List<IngredientResponse> getAllIngredients() {

        return ingredientRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Lay nguyen lieu theo ID
    @Transactional(readOnly = true)
    public IngredientResponse getIngredientById(Long id) {

        Ingredient ingredient = ingredientRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Khong tim thay nguyen lieu"
                ));

        return convertToResponse(ingredient);
    }

    // Chuyen Entity thanh Response DTO
    private IngredientResponse convertToResponse(Ingredient ingredient) {

        BigDecimal availableQuantity = ingredient.getQuantityInStock()
                .subtract(ingredient.getReservedQuantity());

        return new IngredientResponse(
                ingredient.getId(),
                ingredient.getName(),
                ingredient.getUnit(),
                ingredient.getQuantityInStock(),
                ingredient.getReservedQuantity(),
                availableQuantity
        );
    }
}