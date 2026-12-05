package com.example.menuservice.service;

import com.example.menuservice.dto.request.MenuItemRequest;
import com.example.menuservice.dto.response.MenuItemResponse;
import com.example.menuservice.entity.Category;
import com.example.menuservice.entity.MenuItem;
import com.example.menuservice.repository.CategoryRepository;
import com.example.menuservice.repository.MenuItemRepository;
import com.example.menuservice.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final CategoryRepository categoryRepository;

    public MenuItemService(
            MenuItemRepository menuItemRepository,
            CategoryRepository categoryRepository) {

        this.menuItemRepository = menuItemRepository;
        this.categoryRepository = categoryRepository;
    }

    // Chuyen Entity sang Response DTO
    private MenuItemResponse convertToResponse(MenuItem menuItem) {
        return new MenuItemResponse(
                menuItem.getId(),
                menuItem.getName(),
                menuItem.getDescription(),
                menuItem.getPrice(),
                menuItem.getStatus(),
                menuItem.getCategory().getId(),
                menuItem.getCategory().getName()
        );
    }

    // Lay danh sach mon
    public List<MenuItemResponse> getAllMenuItems() {
        return menuItemRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Lay mon theo ID
    public MenuItemResponse getMenuItemById(Long id) {
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Khong tim thay mon co ID: " + id));

        return convertToResponse(menuItem);
    }

    // Them mon
    public MenuItemResponse createMenuItem(MenuItemRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Khong tim thay danh muc co ID: " + request.getCategoryId()));

        MenuItem menuItem = new MenuItem();

        menuItem.setName(request.getName());
        menuItem.setDescription(request.getDescription());
        menuItem.setPrice(request.getPrice());
        menuItem.setStatus(request.getStatus());
        menuItem.setCategory(category);

        MenuItem savedMenuItem = menuItemRepository.save(menuItem);

        return convertToResponse(savedMenuItem);
    }

    // Cap nhat mon
    public MenuItemResponse updateMenuItem(Long id, MenuItemRequest request) {

        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Khong tim thay mon co ID: " + id));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Khong tim thay danh muc co ID: " + request.getCategoryId()));

        menuItem.setName(request.getName());
        menuItem.setDescription(request.getDescription());
        menuItem.setPrice(request.getPrice());
        menuItem.setStatus(request.getStatus());
        menuItem.setCategory(category);

        MenuItem updatedMenuItem = menuItemRepository.save(menuItem);

        return convertToResponse(updatedMenuItem);
    }

    // Xoa mon
    public void deleteMenuItem(Long id) {
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Khong tim thay mon co ID: " + id));

        menuItemRepository.delete(menuItem);
    }
}