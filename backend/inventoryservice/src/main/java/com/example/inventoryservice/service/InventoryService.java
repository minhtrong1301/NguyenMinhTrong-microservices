
package com.example.inventoryservice.service;

import com.example.inventoryservice.dto.OrderConfirmedMessage;
import com.example.inventoryservice.entity.Ingredient;
import com.example.inventoryservice.entity.IngredientReservation;
import com.example.inventoryservice.entity.RecipeIngredient;

import com.example.inventoryservice.repository.IngredientRepository;
import com.example.inventoryservice.repository.IngredientReservationRepository;
import com.example.inventoryservice.repository.RecipeIngredientRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.inventoryservice.dto.OrderPreparationCompletedMessage;
import com.example.inventoryservice.dto.OrderCancelledMessage;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class InventoryService {

        private final IngredientRepository ingredientRepository;
        private final RecipeIngredientRepository recipeIngredientRepository;
        private final IngredientReservationRepository reservationRepository;

        public InventoryService(
                        IngredientRepository ingredientRepository,
                        RecipeIngredientRepository recipeIngredientRepository,
                        IngredientReservationRepository reservationRepository) {

                this.ingredientRepository = ingredientRepository;
                this.recipeIngredientRepository = recipeIngredientRepository;
                this.reservationRepository = reservationRepository;
        }

        // Xử lý giữ chỗ nguyên liệu khi đơn hàng được xác nhận
        @Transactional
        public void reserveIngredients(OrderConfirmedMessage message) {

                // Kiểm tra dữ liệu đơn hàng
                if (message == null
                                || message.orderId() == null
                                || message.orderCode() == null
                                || message.items() == null
                                || message.items().isEmpty()) {
                        throw new IllegalArgumentException(
                                        "Thong tin don hang khong hop le");
                }

                // Tránh xử lý giữ chỗ trùng đơn hàng
                if (reservationRepository.existsByOrderId(message.orderId())) {
                        System.out.println(
                                        "Don hang da duoc xu ly: " + message.orderCode());
                        return;
                }

                // Tổng hợp lượng nguyên liệu cần thiết
                Map<Long, BigDecimal> requiredIngredients = new HashMap<>();

                for (OrderConfirmedMessage.OrderItemMessage item : message.items()) {

                        if (item.menuItemId() == null
                                        || item.quantity() == null
                                        || item.quantity() <= 0) {
                                throw new IllegalArgumentException(
                                                "Thong tin mon hang khong hop le");
                        }

                        // Tìm công thức của món uống
                        List<RecipeIngredient> recipes = recipeIngredientRepository.findByMenuItemId(
                                        item.menuItemId());

                        if (recipes.isEmpty()) {
                                throw new IllegalArgumentException(
                                                "Khong tim thay cong thuc mon: "
                                                                + item.menuItemId());
                        }

                        // Tính lượng nguyên liệu theo số lượng món
                        for (RecipeIngredient recipe : recipes) {

                                Long ingredientId = recipe.getIngredient().getId();

                                BigDecimal requiredQuantity = recipe.getQuantityRequired()
                                                .multiply(BigDecimal.valueOf(item.quantity()));

                                requiredIngredients.merge(
                                                ingredientId,
                                                requiredQuantity,
                                                BigDecimal::add);
                        }
                }

                // Kiểm tra tất cả nguyên liệu trước khi giữ chỗ
                Map<Long, Ingredient> ingredients = new HashMap<>();

                for (Map.Entry<Long, BigDecimal> entry : requiredIngredients.entrySet()) {

                        Ingredient ingredient = ingredientRepository
                                        .findById(entry.getKey())
                                        .orElseThrow(() -> new IllegalArgumentException(
                                                        "Khong tim thay nguyen lieu: " + entry.getKey()));

                        BigDecimal availableQuantity = ingredient.getQuantityInStock()
                                        .subtract(ingredient.getReservedQuantity());

                        if (availableQuantity.compareTo(entry.getValue()) < 0) {
                                throw new IllegalArgumentException(
                                                "Khong du nguyen lieu: " + ingredient.getName());
                        }

                        ingredients.put(ingredient.getId(), ingredient);
                }

                // Nếu tất cả nguyên liệu đủ, tiến hành giữ chỗ
                for (Map.Entry<Long, BigDecimal> entry : requiredIngredients.entrySet()) {

                        Ingredient ingredient = ingredients.get(entry.getKey());

                        ingredient.setReservedQuantity(
                                        ingredient.getReservedQuantity().add(entry.getValue()));

                        ingredientRepository.save(ingredient);

                        IngredientReservation reservation = new IngredientReservation(
                                        message.orderId(),
                                        message.orderCode(),
                                        ingredient,
                                        entry.getValue(),
                                        "RESERVED");

                        reservationRepository.save(reservation);
                }

                System.out.println(
                                "Da giu cho nguyen lieu cho don: " + message.orderCode());
        }

        // Tru nguyen lieu thuc te khi don hang hoan thanh pha che
        @Transactional
        public void consumeReservedIngredients(
                        OrderPreparationCompletedMessage message) {

                // Kiem tra thong tin don hang
                if (message == null
                                || message.orderId() == null
                                || message.orderCode() == null) {

                        throw new IllegalArgumentException(
                                        "Thong tin don hang hoan thanh khong hop le");
                }

                // Tim cac nguyen lieu dang duoc giu cho
                List<IngredientReservation> reservations = reservationRepository.findByOrderIdAndStatus(
                                message.orderId(),
                                "RESERVED");

                if (reservations.isEmpty()) {
                        throw new IllegalArgumentException(
                                        "Khong tim thay nguyen lieu dang giu cho cho don hang: "
                                                        + message.orderCode());
                }

                // Tru tung nguyen lieu khoi ton kho
                for (IngredientReservation reservation : reservations) {

                        Ingredient ingredient = reservation.getIngredient();

                        BigDecimal reservedQuantity = reservation.getReservedQuantity();

                        // Kiem tra so luong ton kho
                        if (ingredient.getQuantityInStock()
                                        .compareTo(reservedQuantity) < 0) {

                                throw new IllegalArgumentException(
                                                "Ton kho khong du nguyen lieu: "
                                                                + ingredient.getName());
                        }

                        // Giam so luong ton kho thuc te
                        ingredient.setQuantityInStock(
                                        ingredient.getQuantityInStock()
                                                        .subtract(reservedQuantity));

                        // Giai phong so luong da giu cho
                        ingredient.setReservedQuantity(
                                        ingredient.getReservedQuantity()
                                                        .subtract(reservedQuantity));

                        ingredientRepository.save(ingredient);

                        // Cap nhat trang thai phieu giu cho
                        reservation.setStatus("CONSUMED");

                        reservationRepository.save(reservation);
                }

                System.out.println(
                                "Da tru nguyen lieu cho don hang: "
                                                + message.orderCode());
        }
        // Giai phong nguyen lieu khi don hang bi huy
@Transactional
public void releaseReservedIngredients(OrderCancelledMessage message) {

        // Kiem tra thong tin don hang
        if (message == null
                        || message.orderId() == null
                        || message.orderCode() == null) {

                throw new IllegalArgumentException(
                                "Thong tin don hang huy khong hop le");
        }

        // Tim cac nguyen lieu dang duoc giu cho
        List<IngredientReservation> reservations = reservationRepository.findByOrderIdAndStatus(
                        message.orderId(),
                        "RESERVED");

        // Khong con phieu RESERVED: co the message da duoc xu ly truoc do
        if (reservations.isEmpty()) {
                System.out.println(
                                "Don hang khong con nguyen lieu can giai phong: "
                                                + message.orderCode());
                return;
        }

        // Giai phong tung nguyen lieu
        for (IngredientReservation reservation : reservations) {

                Ingredient ingredient = reservation.getIngredient();

                BigDecimal reservedQuantity = reservation.getReservedQuantity();

                // Kiem tra so luong dang giu cho
                if (ingredient.getReservedQuantity()
                                .compareTo(reservedQuantity) < 0) {

                        throw new IllegalArgumentException(
                                        "So luong nguyen lieu giu cho khong hop le: "
                                                        + ingredient.getName());
                }

                // Giam so luong nguyen lieu dang giu cho
                ingredient.setReservedQuantity(
                                ingredient.getReservedQuantity()
                                                .subtract(reservedQuantity));

                // Luu lai nguyen lieu
                ingredientRepository.save(ingredient);

                // Cap nhat trang thai phieu giu cho
                reservation.setStatus("RELEASED");

                reservationRepository.save(reservation);
        }

        System.out.println(
                        "Da giai phong nguyen lieu cho don hang: "
                                        + message.orderCode());
}
}
