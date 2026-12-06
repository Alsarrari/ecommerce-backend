package com.ecommerce.cart.mapper;

import com.ecommerce.cart.dto.CartItemResponseDTO;
import com.ecommerce.cart.entity.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartItemMapper {
    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    @Mapping(target = "unitPrice", source = "product.price")
    CartItemResponseDTO toResponse(CartItem cartItem);
}
