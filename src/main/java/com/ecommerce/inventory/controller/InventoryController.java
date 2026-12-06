
package com.ecommerce.inventory.controller;

import com.ecommerce.common.api.ApiResponse;
import com.ecommerce.inventory.dto.InventoryRequestDTO;
import com.ecommerce.inventory.dto.InventoryResponseDTO;
import com.ecommerce.inventory.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    // get inventory by productID
    @GetMapping("/get-by-product/{productId}")
    public ResponseEntity<ApiResponse<InventoryResponseDTO>> getInventoryByProductId(
            @PathVariable Long productId) {

        InventoryResponseDTO inventory =
                inventoryService.getInventoryByProductId(productId);

        return ResponseEntity.ok(
                new ApiResponse<>("Inventory retrieved successfully", inventory)
        );
    }


    @GetMapping("/get-all")
    public ResponseEntity<ApiResponse<List<InventoryResponseDTO>>> getAllInventories() {

        List<InventoryResponseDTO> inventories =
                inventoryService.getAllInventories();

        return ResponseEntity.ok(
                new ApiResponse<>("Inventories retrieved successfully", inventories)
        );
    }


    @PutMapping("/add-stock/{productId}")
    public ResponseEntity<ApiResponse<InventoryResponseDTO>> addStock(
            @PathVariable Long productId,
            @Valid @RequestBody InventoryRequestDTO requestDTO) {

        InventoryResponseDTO inventory =
                inventoryService.addStock(productId, requestDTO);

        return ResponseEntity.ok(
                new ApiResponse<>("Stock added successfully", inventory)
        );
    }


    @PutMapping("/remove-stock/{productId}")
    public ResponseEntity<ApiResponse<InventoryResponseDTO>> removeStock(
            @PathVariable Long productId,
            @Valid @RequestBody InventoryRequestDTO requestDTO) {

        InventoryResponseDTO inventory =
                inventoryService.removeStock(productId, requestDTO);

        return ResponseEntity.ok(
                new ApiResponse<>("Stock removed successfully", inventory)
        );
    }
}
