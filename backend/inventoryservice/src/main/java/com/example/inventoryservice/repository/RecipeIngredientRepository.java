
package com.example.inventoryservice.repository;

import com.example.inventoryservice.entity.RecipeIngredient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecipeIngredientRepository
        extends JpaRepository<RecipeIngredient, Long> {

    List<RecipeIngredient> findByMenuItemId(Long menuItemId);

    List<RecipeIngredient> findByMenuItemIdIn(
            List<Long> menuItemIds
    );
}