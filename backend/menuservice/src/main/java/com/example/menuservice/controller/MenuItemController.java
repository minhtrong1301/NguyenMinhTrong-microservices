
package com.example.menuservice.controller;

import com.example.menuservice.entity.MenuItem;
import com.example.menuservice.service.MenuItemService;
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

    // Lấy tất cả món đồ uống
    @GetMapping
    public ResponseEntity<List<MenuItem>> getAllMenuItems() {
        return ResponseEntity.ok(menuItemService.getAllMenuItems());
    }

    // Lấy món đồ uống theo ID
    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(@PathVariable Long id) {
        return menuItemService.getMenuItemById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Thêm món đồ uống
    @PostMapping
    public ResponseEntity<MenuItem> createMenuItem(@RequestBody MenuItem menuItem) {
        return ResponseEntity.ok(menuItemService.saveMenuItem(menuItem));
    }

    // Cập nhật món đồ uống
    @PutMapping("/{id}")
    public ResponseEntity<MenuItem> updateMenuItem(
            @PathVariable Long id,
            @RequestBody MenuItem menuItem) {

        return menuItemService.getMenuItemById(id)
                .map(existingMenuItem -> {
                    existingMenuItem.setName(menuItem.getName());
                    existingMenuItem.setDescription(menuItem.getDescription());
                    existingMenuItem.setPrice(menuItem.getPrice());
                    existingMenuItem.setStatus(menuItem.getStatus());
                    existingMenuItem.setCategory(menuItem.getCategory());

                    return ResponseEntity.ok(
                            menuItemService.saveMenuItem(existingMenuItem)
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Xóa món đồ uống
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {
        if (menuItemService.getMenuItemById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        menuItemService.deleteMenuItem(id);
        return ResponseEntity.noContent().build();
    }
}
