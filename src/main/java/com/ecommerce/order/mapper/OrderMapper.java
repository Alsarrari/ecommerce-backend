
package com.ecommerce.order.mapper;

import com.ecommerce.order.dto.OrderItemResponseDTO;
import com.ecommerce.order.dto.OrderResponseDTO;
import com.ecommerce.order.entity.Order;
import com.ecommerce.order.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "couponCode", source = "coupon.code")
    OrderResponseDTO toResponse(Order order);

    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "productName")
    OrderItemResponseDTO toItemResponse(OrderItem orderItem);
}
