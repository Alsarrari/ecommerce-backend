package com.ecommerce.cart.controller;

import com.ecommerce.cart.dto.AddToCartRequestDTO;
import com.ecommerce.cart.dto.UpdateCartItemRequestDTO;
import com.ecommerce.cart.dto.CartResponseDTO;
import com.ecommerce.cart.dto.CartItemResponseDTO;
import com.ecommerce.cart.service.CartService;
import com.ecommerce.common.api.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carts")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    // Add product to cart
    @PostMapping("/{cartId}/items")
    public ResponseEntity<ApiResponse<CartItemResponseDTO>> addToCart(
            @PathVariable Long cartId,
           @Valid @RequestBody AddToCartRequestDTO requestDTO) {

        CartItemResponseDTO response = cartService.addToCart(cartId, requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("Product added to cart successfully", response));
    }

    // Get cart
    @GetMapping("/{cartId}")
    public ResponseEntity<ApiResponse<CartResponseDTO>> getCart(@PathVariable Long cartId) {

        CartResponseDTO response = cartService.getCart(cartId);

        return ResponseEntity.ok(
                new ApiResponse("Cart retrieved successfully", response));
    }

    // Update cart item
    @PutMapping("/{cartId}/items/{itemId}")
    public ResponseEntity<ApiResponse<CartItemResponseDTO>> updateCartItem(
            @PathVariable Long cartId,
            @PathVariable Long itemId,
           @Valid @RequestBody UpdateCartItemRequestDTO requestDTO) {

        CartItemResponseDTO response =
                cartService.updateCartItem(cartId, itemId, requestDTO);

        return ResponseEntity.ok(
                new ApiResponse("Cart item updated successfully", response));
    }

    // Remove cart item
    @DeleteMapping("/{cartId}/items/{itemId}")
    public ResponseEntity<ApiResponse<Void>> removeCartItem(
            @PathVariable Long cartId,
            @PathVariable Long itemId) {

        cartService.removeCartItem(cartId, itemId);

        return ResponseEntity.ok(
                new ApiResponse("Cart item removed successfully", null));
    }

    // Clear cart
    @DeleteMapping("/{cartId}/items")
    public ResponseEntity<ApiResponse<Void>> clearCart(@PathVariable Long cartId) {

        cartService.clearCart(cartId);

        return ResponseEntity.ok(
                new ApiResponse("Cart cleared successfully", null));
    }
}