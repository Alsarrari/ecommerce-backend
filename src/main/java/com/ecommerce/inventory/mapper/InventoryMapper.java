package com.ecommerce.inventory.mapper;

import com.ecommerce.inventory.dto.InventoryResponseDTO;
import com.ecommerce.inventory.entity.Inventory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InventoryMapper {
    @Mapping(target = "productId",source = "product.id")
    @Mapping(target = "productName",source = "product.name")
    @Mapping(
            target = "availableQuantity",
            expression = "java(inventory.getQuantity() - inventory.getReservedQuantity())"
    )
    InventoryResponseDTO toResponse(Inventory inventory);
}
