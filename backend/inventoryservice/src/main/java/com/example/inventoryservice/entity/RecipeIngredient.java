
package com.example.inventoryservice.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(
    name = "recipe_ingredients",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"menu_item_id", "ingredient_id"}
        )
    }
)
public class RecipeIngredient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ID món uống lấy từ Menu Service
    @Column(name = "menu_item_id", nullable = false)
    private Long menuItemId;

    // Nguyên liệu được sử dụng
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingredient_id", nullable = false)
    private Ingredient ingredient;

    // Lượng nguyên liệu cần cho một món
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal quantityRequired;

    public RecipeIngredient() {
    }

    public RecipeIngredient(
            Long menuItemId,
            Ingredient ingredient,
            BigDecimal quantityRequired) {
        this.menuItemId = menuItemId;
        this.ingredient = ingredient;
        this.quantityRequired = quantityRequired;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMenuItemId() {
        return menuItemId;
    }

    public void setMenuItemId(Long menuItemId) {
        this.menuItemId = menuItemId;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public void setIngredient(Ingredient ingredient) {
        this.ingredient = ingredient;
    }

    public BigDecimal getQuantityRequired() {
        return quantityRequired;
    }

    public void setQuantityRequired(BigDecimal quantityRequired) {
        this.quantityRequired = quantityRequired;
    }
}