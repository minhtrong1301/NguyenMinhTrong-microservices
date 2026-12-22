
package com.example.inventoryservice.controller;

import com.example.inventoryservice.dto.IngredientReservationResponse;
import com.example.inventoryservice.service.IngredientReservationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredient-reservations")
public class IngredientReservationController {

    private final IngredientReservationService reservationService;

    public IngredientReservationController(
            IngredientReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // Lay tat ca lich su giu cho
    @GetMapping
    public ResponseEntity<List<IngredientReservationResponse>>
            getAllReservations() {

        return ResponseEntity.ok(
                reservationService.getAllReservations()
        );
    }

    // Lay lich su giu cho theo ID don hang
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<IngredientReservationResponse>>
            getReservationsByOrderId(@PathVariable Long orderId) {

        return ResponseEntity.ok(
                reservationService.getReservationsByOrderId(orderId)
        );
    }
}
