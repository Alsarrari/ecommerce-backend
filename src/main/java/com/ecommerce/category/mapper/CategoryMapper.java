package com.ecommerce.category.mapper;

import com.ecommerce.category.dto.CategoryRequestDTO;
import com.ecommerce.category.dto.CategoryResponseDTO;
import com.ecommerce.category.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    @Mapping(target = "id",ignore = true)
    Category toCategory (CategoryRequestDTO requestDTO);
    CategoryResponseDTO toResponse(Category category);
}
