package com.ecommerce.category.controller;

import com.ecommerce.category.dto.CategoryRequestDTO;
import com.ecommerce.category.dto.CategoryResponseDTO;
import com.ecommerce.category.service.CategoryService;
import com.ecommerce.common.api.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/category")
public class CategoryController {
    private final CategoryService categoryService;
    @PostMapping("/add")
    public ResponseEntity<ApiResponse<CategoryResponseDTO>> addCategory(@Valid @RequestBody CategoryRequestDTO requestDTO){
        CategoryResponseDTO saveCategory=categoryService.addCategory(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Category added successfully",saveCategory));
    }
    @GetMapping("/get-by/{id}")
    public ResponseEntity<ApiResponse<CategoryResponseDTO>> getCategoryById(@PathVariable Long id){
       CategoryResponseDTO categoryId= categoryService.getCategoryById(id);
        return ResponseEntity.ok()
                .body(new ApiResponse<>("Category retrieved successfully",categoryId));
    }
    @GetMapping("/get-all")
    public ResponseEntity<ApiResponse<List<CategoryResponseDTO>>> getAllCategories (){
      List<CategoryResponseDTO> categoryAll=  categoryService.getAllCategories();
        return ResponseEntity.ok()
                .body(new ApiResponse<>("Category retrieved successfully",categoryAll));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<CategoryResponseDTO>> updateCategory(@PathVariable Long id,
                                                               @Valid @RequestBody CategoryRequestDTO requestDTO){
        CategoryResponseDTO updateCategory=categoryService.updateCategory(id, requestDTO);
        return ResponseEntity.ok()
                .body(new ApiResponse<>("Category updated successfully",updateCategory));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> deleteCategory(@PathVariable Long id){
       categoryService.deleteCategory(id);
        return ResponseEntity.ok()
                .body(new ApiResponse<>("category deleted successfully","deleted"));
    }
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<CategoryResponseDTO>>> searchCategories(@RequestParam String name){
        List<CategoryResponseDTO> searchCategory=categoryService.searchCategories(name);
        return ResponseEntity.ok()
                .body(new ApiResponse<>("Category search successfully",searchCategory));
    }

}
