
package com.example.inventoryservice.repository;

import com.example.inventoryservice.entity.IngredientReservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IngredientReservationRepository
        extends JpaRepository<IngredientReservation, Long> {

    // Lấy danh sách nguyên liệu đã giữ của một đơn hàng
    List<IngredientReservation> findByOrderId(Long orderId);

    // Kiểm tra đơn hàng đã có lịch sử giữ nguyên liệu chưa
    boolean existsByOrderId(Long orderId);

    // Lấy danh sách giữ chỗ theo trạng thái
    List<IngredientReservation> findByStatus(String status);
    List<IngredientReservation> findByOrderIdAndStatus(
        Long orderId,
        String status
);
}
