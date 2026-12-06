package com.ecommerce.product.controller;

import com.ecommerce.common.api.ApiResponse;
import com.ecommerce.product.dto.ProductRequestDTO;
import com.ecommerce.product.dto.ProductResponseDTO;
import com.ecommerce.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/product")
public class ProductController {
    private final ProductService productService;
    @PostMapping("/add")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> addProduct(@Valid @RequestBody ProductRequestDTO requestDTO){
        ProductResponseDTO savedProduct= productService.addProduct(requestDTO);
         return ResponseEntity.status(HttpStatus.CREATED)
                 .body(new ApiResponse<>("product added successfully",savedProduct));
    }
    @GetMapping("/get-by/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> getProductById(@PathVariable Long id){
        ProductResponseDTO byId=productService.getProductById(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Product retrieved successfully",byId) );
    }
    @GetMapping("/get-all")
    public  ResponseEntity<ApiResponse<List<ProductResponseDTO>>> getAllProducts(){
        List<ProductResponseDTO> getAll=productService.getAllProducts();
        return ResponseEntity.ok()
                .body(new ApiResponse<>("Product retrieved successfully",getAll));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> updateProduct(@PathVariable Long id ,
                                                                       @Valid @RequestBody ProductRequestDTO requestDTO){
        ProductResponseDTO update=productService.updateProduct(id, requestDTO);
        return ResponseEntity.ok()
                .body(new ApiResponse<>("product updated successfully",update));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> deleteProduct(@PathVariable Long id){
         productService.deleteProduct(id);
         return ResponseEntity.ok()
                 .body(new ApiResponse<>("product deleted successfully","deleted"));
    }
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ProductResponseDTO>>> searchProduct(@RequestParam String name){
      List<ProductResponseDTO> search=  productService.searchProduct(name);
        return ResponseEntity.ok()
                .body(new ApiResponse<>("product search successfully",search));
    }
}
