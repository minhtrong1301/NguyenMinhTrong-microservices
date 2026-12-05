package com.example.menuservice.controller;

import com.example.menuservice.dto.MenuItemRequest;
import com.example.menuservice.dto.MenuItemResponse;
import com.example.menuservice.service.MenuItemService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu-items")
@CrossOrigin(origins = "*")
public class MenuItemController {

    private final MenuItemService menuItemService;

    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    // Lay danh sach mon
    @GetMapping
    public ResponseEntity<List<MenuItemResponse>> getAllMenuItems() {
        return ResponseEntity.ok(menuItemService.getAllMenuItems());
    }

    // Lay mon theo ID
    @GetMapping("/{id}")
    public ResponseEntity<MenuItemResponse> getMenuItemById(@PathVariable Long id) {
        return ResponseEntity.ok(menuItemService.getMenuItemById(id));
    }

    // Them mon
    @PostMapping
    public ResponseEntity<MenuItemResponse> createMenuItem(
            @Valid @RequestBody MenuItemRequest request) {

        MenuItemResponse response = menuItemService.createMenuItem(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Cap nhat mon
    @PutMapping("/{id}")
    public ResponseEntity<MenuItemResponse> updateMenuItem(
            @PathVariable Long id,
            @Valid @RequestBody MenuItemRequest request) {

        return ResponseEntity.ok(menuItemService.updateMenuItem(id, request));
    }

    // Xoa mon
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {

        menuItemService.deleteMenuItem(id);

        return ResponseEntity.noContent().build();
    }

//     // API tam thoi de kiem tra loi 502
// @GetMapping("/test-error")
// public ResponseEntity<String> testError() {
//     return ResponseEntity
//             .status(HttpStatus.INTERNAL_SERVER_ERROR)
//             .body("Menu Service Internal Server Error");
// }
}