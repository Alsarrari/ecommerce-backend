
package com.ecommerce.inventory.service;

import com.ecommerce.common.exception.BadRequestException;
import com.ecommerce.common.exception.ResourceNotFoundException;
import com.ecommerce.inventory.dto.InventoryRequestDTO;
import com.ecommerce.inventory.dto.InventoryResponseDTO;
import com.ecommerce.inventory.entity.Inventory;
import com.ecommerce.inventory.mapper.InventoryMapper;
import com.ecommerce.inventory.repository.InventoryRepository;
import com.ecommerce.product.entity.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final InventoryMapper inventoryMapper;

    @Transactional
    public void createInventory(Product product) {
        Inventory inventory = new Inventory();
        inventory.setProduct(product);
        inventory.setQuantity(0);
        inventory.setReservedQuantity(0);
        inventoryRepository.save(inventory);
    }

    @Transactional(readOnly = true)
    public InventoryResponseDTO getInventoryByProductId(Long productId) {
        Inventory inventory = inventoryRepository.findByProductId(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found"));
        return inventoryMapper.toResponse(inventory);
    }


    @Transactional(readOnly = true)
    public List<InventoryResponseDTO> getAllInventories() {
        return inventoryRepository.findAll()
                .stream()
                .map(inventoryMapper::toResponse)
                .toList();
    }

    @Transactional
    public InventoryResponseDTO addStock(
            Long productId, InventoryRequestDTO requestDTO) {

        if (requestDTO == null || requestDTO.getQuantity() == null
                || requestDTO.getQuantity() <= 0) {
            throw new BadRequestException("Quantity must be greater than zero");
        }
        Inventory inventory = inventoryRepository.findByProductId(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found"));
        inventory.setQuantity(
                inventory.getQuantity() + requestDTO.getQuantity());
        Inventory savedInventory = inventoryRepository.save(inventory);
        return inventoryMapper.toResponse(savedInventory);
    }
    @Transactional
    public InventoryResponseDTO removeStock(
            Long productId, InventoryRequestDTO requestDTO) {
        if (requestDTO == null || requestDTO.getQuantity() == null
                || requestDTO.getQuantity() <= 0) {
            throw new BadRequestException("Quantity must be greater than zero");
        }
        Inventory inventory = inventoryRepository.findByProductId(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found"));
        int availableQuantity = inventory.getQuantity()
                - inventory.getReservedQuantity();
        if (requestDTO.getQuantity() > availableQuantity) {
            throw new BadRequestException("Insufficient available stock");
        }
        inventory.setQuantity(
                inventory.getQuantity() - requestDTO.getQuantity());
        Inventory savedInventory = inventoryRepository.save(inventory);
        return inventoryMapper.toResponse(savedInventory);
    }
}
