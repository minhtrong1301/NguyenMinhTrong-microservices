
package com.example.orderservice.service;

import com.example.orderservice.entity.CafeTable;
import com.example.orderservice.repository.CafeTableRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CafeTableService {

    private final CafeTableRepository cafeTableRepository;

    public CafeTableService(CafeTableRepository cafeTableRepository) {
        this.cafeTableRepository = cafeTableRepository;
    }

    public List<CafeTable> getAllCafeTables() {
        return cafeTableRepository.findAll();
    }

    public Optional<CafeTable> getCafeTableById(Long id) {
        return cafeTableRepository.findById(id);
    }

    public CafeTable saveCafeTable(CafeTable cafeTable) {
        return cafeTableRepository.save(cafeTable);
    }

    public void deleteCafeTable(Long id) {
        cafeTableRepository.deleteById(id);
    }
}
