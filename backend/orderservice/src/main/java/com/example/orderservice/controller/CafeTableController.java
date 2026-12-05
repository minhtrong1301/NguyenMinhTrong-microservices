
package com.example.orderservice.controller;

import com.example.orderservice.dto.request.CafeTableRequest;
import com.example.orderservice.dto.response.CafeTableResponse;
import com.example.orderservice.service.CafeTableService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cafe-tables")
@CrossOrigin(origins = "*")
public class CafeTableController {

    private final CafeTableService cafeTableService;

    public CafeTableController(CafeTableService cafeTableService) {
        this.cafeTableService = cafeTableService;
    }

    // Lay danh sach ban
    @GetMapping
    public ResponseEntity<List<CafeTableResponse>> getAllCafeTables() {
        return ResponseEntity.ok(cafeTableService.getAllCafeTables());
    }

    // Lay ban theo ID
    @GetMapping("/{id}")
    public ResponseEntity<CafeTableResponse> getCafeTableById(
            @PathVariable Long id) {

        return ResponseEntity.ok(cafeTableService.getCafeTableById(id));
    }

    // Them ban moi
    @PostMapping
    public ResponseEntity<CafeTableResponse> createCafeTable(
            @Valid @RequestBody CafeTableRequest request) {

        CafeTableResponse response = cafeTableService.createCafeTable(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Cap nhat ban
    @PutMapping("/{id}")
    public ResponseEntity<CafeTableResponse> updateCafeTable(
            @PathVariable Long id,
            @Valid @RequestBody CafeTableRequest request) {

        return ResponseEntity.ok(
                cafeTableService.updateCafeTable(id, request)
        );
    }

    // Xoa ban
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCafeTable(@PathVariable Long id) {

        cafeTableService.deleteCafeTable(id);

        return ResponseEntity.noContent().build();
    }
}
