package com.ecommerce.cart.service;

import com.ecommerce.cart.dto.AddToCartRequestDTO;
import com.ecommerce.cart.dto.CartItemResponseDTO;
import com.ecommerce.cart.dto.CartResponseDTO;
import com.ecommerce.cart.dto.UpdateCartItemRequestDTO;
import com.ecommerce.cart.entity.Cart;
import com.ecommerce.cart.entity.CartItem;
import com.ecommerce.cart.mapper.CartItemMapper;
import com.ecommerce.cart.mapper.CartMapper;
import com.ecommerce.cart.repository.CartItemRepository;
import com.ecommerce.cart.repository.CartRepository;
import com.ecommerce.common.exception.ResourceNotFoundException;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.repository.ProductRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    private final CartMapper cartMapper;
    private final CartItemMapper cartItemMapper;



    // 1. Add Product To Cart
    @Transactional
    public CartItemResponseDTO addToCart(Long cartId, AddToCartRequestDTO requestDTO) {

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        Product product = productRepository.findById(requestDTO.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        CartItem item = cartItemRepository
                .findByCartIdAndProductId(cartId, product.getId())
                .orElse(null);

        if (item != null) {
            item.setQuantity(item.getQuantity() + requestDTO.getQuantity());
        } else {
            item = new CartItem();
            item.setCart(cart);
            item.setProduct(product);
            item.setQuantity(requestDTO.getQuantity());
        }

        CartItem savedItem = cartItemRepository.save(item);


        return cartItemMapper.toResponse(savedItem);
    }


    // 2. Get Cart
    @Transactional(readOnly = true)
    public CartResponseDTO getCart(Long cartId) {

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        cart.setItems(cartItemRepository.findByCartId(cartId));

        CartResponseDTO response = cartMapper.toResponse(cart);

        int totalItems = 0;
        BigDecimal totalPrice = BigDecimal.ZERO;

        for (CartItem item : cart.getItems()) {

            totalItems += item.getQuantity();

            BigDecimal subtotal = item.getProduct().getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));

            totalPrice = totalPrice.add(subtotal);
        }

        response.setTotalItems(totalItems);
        response.setTotalPrice(totalPrice);

        return response;
    }


    // 3. Update Cart Item
    @Transactional
    public CartItemResponseDTO updateCartItem(Long cartId, Long itemId,
                                              UpdateCartItemRequestDTO requestDTO) {

        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

        if (!item.getCart().getId().equals(cartId)) {
            throw new ResourceNotFoundException("Cart item not found in this cart");
        }

        item.setQuantity(requestDTO.getQuantity());

        CartItem savedItem = cartItemRepository.save(item);

        return cartItemMapper.toResponse(savedItem);
    }


    // 4. Remove Cart Item
    @Transactional
    public void removeCartItem(Long cartId, Long itemId) {

        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

        if (!item.getCart().getId().equals(cartId)) {
            throw new ResourceNotFoundException("Cart item not found in this cart");
        }

        cartItemRepository.delete(item);
    }


    // 5. Clear Cart
    @Transactional
    public void clearCart(Long cartId) {

        if (!cartRepository.existsById(cartId)) {
            throw new ResourceNotFoundException("Cart not found");
        }

        cartItemRepository.deleteByCartId(cartId);
    }

}
