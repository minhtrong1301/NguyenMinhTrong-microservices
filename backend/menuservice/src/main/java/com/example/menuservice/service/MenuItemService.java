
package com.example.menuservice.service;

import com.example.menuservice.entity.MenuItem;
import com.example.menuservice.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;

    public MenuItemService(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    // Lấy tất cả món đồ uống
    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    // Lấy món đồ uống theo ID
    public Optional<MenuItem> getMenuItemById(Long id) {
        return menuItemRepository.findById(id);
    }

    // Thêm hoặc cập nhật món đồ uống
    public MenuItem saveMenuItem(MenuItem menuItem) {
        return menuItemRepository.save(menuItem);
    }

    // Xóa món đồ uống theo ID
    public void deleteMenuItem(Long id) {
        menuItemRepository.deleteById(id);
    }
}
