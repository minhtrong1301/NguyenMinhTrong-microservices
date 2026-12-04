
package com.example.orderservice.controller;

import com.example.orderservice.entity.CartItem;
import com.example.orderservice.service.CartItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart-items")
@CrossOrigin(origins = "*")
public class CartItemController {

    private final CartItemService cartItemService;

    public CartItemController(CartItemService cartItemService) {
        this.cartItemService = cartItemService;
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getAllCartItems() {
        return ResponseEntity.ok(cartItemService.getAllCartItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CartItem> getCartItemById(@PathVariable Long id) {
        return cartItemService.getCartItemById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CartItem> createCartItem(@RequestBody CartItem cartItem) {
        return ResponseEntity.ok(cartItemService.saveCartItem(cartItem));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CartItem> updateCartItem(
            @PathVariable Long id,
            @RequestBody CartItem cartItem) {

        return cartItemService.getCartItemById(id)
                .map(existingItem -> {
                    existingItem.setMenuItemId(cartItem.getMenuItemId());
                    existingItem.setMenuItemName(cartItem.getMenuItemName());
                    existingItem.setQuantity(cartItem.getQuantity());
                    existingItem.setPrice(cartItem.getPrice());
                    existingItem.setCart(cartItem.getCart());

                    return ResponseEntity.ok(
                            cartItemService.saveCartItem(existingItem)
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCartItem(@PathVariable Long id) {
        if (cartItemService.getCartItemById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        cartItemService.deleteCartItem(id);
        return ResponseEntity.noContent().build();
    }
}
