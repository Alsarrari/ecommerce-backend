
package com.ecommerce.order.controller;

import com.ecommerce.common.api.ApiResponse;
import com.ecommerce.order.dto.OrderRequestDTO;
import com.ecommerce.order.dto.OrderResponseDTO;
import com.ecommerce.order.entity.OrderStatus;
import com.ecommerce.order.service.OrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponseDTO>> createOrder(
            @Valid @RequestBody OrderRequestDTO requestDTO) {

        OrderResponseDTO response = orderService.createOrder(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Order created successfully", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<OrderResponseDTO>>> getAllOrders() {

        List<OrderResponseDTO> orders = orderService.getAllOrders();

        return ResponseEntity.ok(
                new ApiResponse<>("Orders retrieved successfully", orders));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponseDTO>> getOrderById(
            @PathVariable Long id) {

        OrderResponseDTO order = orderService.getOrderById(id);

        return ResponseEntity.ok(
                new ApiResponse<>("Order retrieved successfully", order));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ApiResponse<List<OrderResponseDTO>>> getOrdersByCustomerId(
            @PathVariable Long customerId) {

        List<OrderResponseDTO> orders =
                orderService.getOrdersByCustomerId(customerId);

        return ResponseEntity.ok(
                new ApiResponse<>("Customer orders retrieved successfully", orders));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<OrderResponseDTO>>> getOrdersByStatus(
            @PathVariable OrderStatus status) {

        List<OrderResponseDTO> orders = orderService.getOrdersByStatus(status);

        return ResponseEntity.ok(
                new ApiResponse<>("Orders retrieved successfully", orders));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<OrderResponseDTO>> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {

        OrderResponseDTO order = orderService.updateOrderStatus(id, status);

        return ResponseEntity.ok(
                new ApiResponse<>("Order status updated successfully", order));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteOrder(
            @PathVariable Long id) {

        orderService.deleteOrder(id);

        return ResponseEntity.ok(
                new ApiResponse<>("Order deleted successfully", null));
    }
}
