package com.ecommerce.category.service;

import com.ecommerce.category.dto.CategoryRequestDTO;
import com.ecommerce.category.dto.CategoryResponseDTO;
import com.ecommerce.category.entity.Category;
import com.ecommerce.category.mapper.CategoryMapper;
import com.ecommerce.category.repository.CategoryRepository;
import com.ecommerce.common.exception.BadRequestException;
import com.ecommerce.common.exception.ConflictException;
import com.ecommerce.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryResponseDTO addCategory(CategoryRequestDTO requestDTO) {
        if (requestDTO == null) {
            throw new BadRequestException("Category data is required");
        }
        String name = requestDTO.getName();

        if (name == null || name.isBlank()) {
            throw new BadRequestException("Category name is required");
        }
        requestDTO.setName(name.trim());
        if (categoryRepository.existsByName(requestDTO.getName())) {
            throw new ConflictException("Category name already exists");
        }
         Category category=  categoryMapper.toCategory(requestDTO);
        Category saveCategory=categoryRepository.save(category);
        return categoryMapper.toResponse(saveCategory);
    }
    public CategoryResponseDTO getCategoryById(Long id){
       Category categoryId= categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        return categoryMapper.toResponse(categoryId);
    }
    public List<CategoryResponseDTO> getAllCategories(){
       return categoryRepository.findAll()
               .stream()
               .map(categoryMapper::toResponse)
               .toList();
    }
    public CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO requestDTO) {

        if (requestDTO == null) {
            throw new BadRequestException("Category data is required");
        }

        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        String name = requestDTO.getName();

        if (name == null || name.isBlank()) {
            throw new BadRequestException("Category name is required");
        }

        name = name.trim();

        if (categoryRepository.existsByName(name)
                && !existingCategory.getName().equalsIgnoreCase(name)) {
            throw new ConflictException("Category name already exists");
        }

        existingCategory.setName(name);
        existingCategory.setDescription(requestDTO.getDescription());
        Category saveCategory=categoryRepository.save(existingCategory);
        return categoryMapper.toResponse(saveCategory);
    }
    public void deleteCategory(Long id){
       categoryRepository.findById(id)
                       .orElseThrow(()-> new ResourceNotFoundException("the category not found"));
        categoryRepository.deleteById(id);
    }
    public List<CategoryResponseDTO> searchCategories(String name){

        if (name==null || name.isBlank()){
            throw new BadRequestException("Category name is required");
        }
        name = name.trim();
        return categoryRepository.findByNameContaining(name)
                .stream()
                .map(categoryMapper::toResponse)
                .toList();
    }



}
