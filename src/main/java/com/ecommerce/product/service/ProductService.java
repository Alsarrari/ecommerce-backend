package com.ecommerce.product.service;

import com.ecommerce.category.entity.Category;
import com.ecommerce.category.repository.CategoryRepository;
import com.ecommerce.common.exception.BadRequestException;
import com.ecommerce.common.exception.ConflictException;
import com.ecommerce.common.exception.ResourceNotFoundException;
import com.ecommerce.inventory.entity.Inventory;
import com.ecommerce.inventory.service.InventoryService;
import com.ecommerce.product.dto.ProductRequestDTO;
import com.ecommerce.product.dto.ProductResponseDTO;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.mapper.ProductMapper;
import com.ecommerce.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;
    private final InventoryService inventoryService;
    @Transactional
    public ProductResponseDTO addProduct(ProductRequestDTO requestDTO) {
        if (requestDTO == null ) {
            throw new BadRequestException("Product data is required");
        }
        if (productRepository.existsBySku(requestDTO.getSku())) {
            throw new ConflictException("Product SKU already exists");
        }
      Category category= categoryRepository.findById(requestDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Product product = productMapper.toProduct(requestDTO);
        product.setCategory(category);
            Product saveProduct=productRepository.save(product);
        inventoryService.createInventory(saveProduct);
            return productMapper.toResponse(saveProduct);
    }

    public ProductResponseDTO getProductById(Long id){
        Product productId=productRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Product not found"));

        return productMapper.toResponse(productId);
    }
    public List<ProductResponseDTO> getAllProducts(){
      return   productRepository.findAll()
                .stream()
              .map(productMapper::toResponse)
                .toList();
    }
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO requestDTO) {
        if (requestDTO == null) {
            throw new BadRequestException("Product data is required");
        }
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        if (productRepository.existsBySku(requestDTO.getSku())
                && !existingProduct.getSku().equalsIgnoreCase(requestDTO.getSku())) {
            throw new ConflictException("Product SKU already exists");
        }
        Category category = categoryRepository.findById(requestDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        existingProduct.setName(requestDTO.getName());
        existingProduct.setDescription(requestDTO.getDescription());
        existingProduct.setPrice(requestDTO.getPrice());
        existingProduct.setSku(requestDTO.getSku());
        existingProduct.setCategory(category);

        Product updatedProduct = productRepository.save(existingProduct);

        return productMapper.toResponse(updatedProduct);
    }
    public void deleteProduct(Long id ){
        productRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("product not found"));
        productRepository.deleteById(id);
    }
    public List<ProductResponseDTO> searchProduct(String name){
        if (name==null || name.isBlank()){
            throw new BadRequestException("Product name is required");
        }
        name=name.trim();
        return productRepository.findByNameContaining(name)
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

}