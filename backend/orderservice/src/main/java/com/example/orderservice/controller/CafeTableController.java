
package com.example.orderservice.controller;

import com.example.orderservice.entity.CafeTable;
import com.example.orderservice.service.CafeTableService;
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

    @GetMapping
    public ResponseEntity<List<CafeTable>> getAllCafeTables() {
        return ResponseEntity.ok(cafeTableService.getAllCafeTables());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CafeTable> getCafeTableById(@PathVariable Long id) {
        return cafeTableService.getCafeTableById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CafeTable> createCafeTable(@RequestBody CafeTable cafeTable) {
        return ResponseEntity.ok(cafeTableService.saveCafeTable(cafeTable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CafeTable> updateCafeTable(
            @PathVariable Long id,
            @RequestBody CafeTable cafeTable) {

        return cafeTableService.getCafeTableById(id)
                .map(existingTable -> {
                    existingTable.setTableNumber(cafeTable.getTableNumber());
                    existingTable.setCapacity(cafeTable.getCapacity());
                    existingTable.setStatus(cafeTable.getStatus());

                    return ResponseEntity.ok(
                            cafeTableService.saveCafeTable(existingTable)
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCafeTable(@PathVariable Long id) {
        if (cafeTableService.getCafeTableById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        cafeTableService.deleteCafeTable(id);
        return ResponseEntity.noContent().build();
    }
}

