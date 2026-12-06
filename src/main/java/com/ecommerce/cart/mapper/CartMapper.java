package com.ecommerce.cart.mapper;

import com.ecommerce.cart.dto.CartResponseDTO;
import com.ecommerce.cart.entity.Cart;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",uses = CartItemMapper.class)
public interface CartMapper {
    @Mapping(target = "customerId", source = "customer.id")

    CartResponseDTO toResponse(Cart cart);

}
