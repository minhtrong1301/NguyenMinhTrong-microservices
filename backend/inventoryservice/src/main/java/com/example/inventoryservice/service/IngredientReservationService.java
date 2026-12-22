
package com.example.inventoryservice.service;

import com.example.inventoryservice.dto.IngredientReservationResponse;
import com.example.inventoryservice.entity.IngredientReservation;
import com.example.inventoryservice.repository.IngredientReservationRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class IngredientReservationService {

    private final IngredientReservationRepository reservationRepository;

    public IngredientReservationService(
            IngredientReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    // Lay tat ca lich su giu cho nguyen lieu
    @Transactional(readOnly = true)
    public List<IngredientReservationResponse> getAllReservations() {

        return reservationRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Lay lich su giu cho theo ID don hang
    @Transactional(readOnly = true)
    public List<IngredientReservationResponse> getReservationsByOrderId(
            Long orderId) {

        if (orderId == null || orderId <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "ID don hang khong hop le"
            );
        }

        List<IngredientReservation> reservations =
                reservationRepository.findByOrderId(orderId);

        if (reservations.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Khong tim thay lich su giu cho cua don hang"
            );
        }

        return reservations.stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Chuyen Entity thanh Response DTO
    private IngredientReservationResponse convertToResponse(
            IngredientReservation reservation) {

        return new IngredientReservationResponse(
                reservation.getId(),
                reservation.getOrderId(),
                reservation.getOrderCode(),
                reservation.getIngredient().getId(),
                reservation.getIngredient().getName(),
                reservation.getIngredient().getUnit(),
                reservation.getReservedQuantity(),
                reservation.getStatus()
        );
    }
}
