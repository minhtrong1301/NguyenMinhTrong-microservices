
package com.example.orderservice.service;

import com.example.orderservice.dto.request.CafeTableRequest;
import com.example.orderservice.dto.response.CafeTableResponse;
import com.example.orderservice.entity.CafeTable;
import com.example.orderservice.exception.ResourceNotFoundException;
import com.example.orderservice.repository.CafeTableRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CafeTableService {

    private final CafeTableRepository cafeTableRepository;

    public CafeTableService(CafeTableRepository cafeTableRepository) {
        this.cafeTableRepository = cafeTableRepository;
    }

    // Chuyen Entity sang Response DTO
    private CafeTableResponse convertToResponse(CafeTable cafeTable) {
        return new CafeTableResponse(
                cafeTable.getId(),
                cafeTable.getTableNumber(),
                cafeTable.getCapacity(),
                cafeTable.getStatus()
        );
    }

    // Lay danh sach ban
    public List<CafeTableResponse> getAllCafeTables() {
        return cafeTableRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Lay ban theo ID
    public CafeTableResponse getCafeTableById(Long id) {
        CafeTable cafeTable = cafeTableRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Khong tim thay ban co ID: " + id));

        return convertToResponse(cafeTable);
    }

    // Them ban moi
    public CafeTableResponse createCafeTable(CafeTableRequest request) {

        CafeTable cafeTable = new CafeTable();

        cafeTable.setTableNumber(request.getTableNumber());
        cafeTable.setCapacity(request.getCapacity());
        cafeTable.setStatus(request.getStatus());

        CafeTable savedCafeTable = cafeTableRepository.save(cafeTable);

        return convertToResponse(savedCafeTable);
    }

    // Cap nhat ban
    public CafeTableResponse updateCafeTable(Long id, CafeTableRequest request) {

        CafeTable cafeTable = cafeTableRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Khong tim thay ban co ID: " + id));

        cafeTable.setTableNumber(request.getTableNumber());
        cafeTable.setCapacity(request.getCapacity());
        cafeTable.setStatus(request.getStatus());

        CafeTable updatedCafeTable = cafeTableRepository.save(cafeTable);

        return convertToResponse(updatedCafeTable);
    }

    // Xoa ban
    public void deleteCafeTable(Long id) {

        CafeTable cafeTable = cafeTableRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Khong tim thay ban co ID: " + id));

        cafeTableRepository.delete(cafeTable);
    }
}
