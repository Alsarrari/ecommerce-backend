package com.ecommerce.product.mapper;

import com.ecommerce.product.dto.ProductRequestDTO;
import com.ecommerce.product.dto.ProductResponseDTO;
import com.ecommerce.product.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "category", ignore = true )
    Product toProduct(ProductRequestDTO requestDTO);
    @Mapping(target = "categoryId" , source = "category.id")
    @Mapping(target = "categoryName" , source = "category.name")
    ProductResponseDTO toResponse(Product product);
}
