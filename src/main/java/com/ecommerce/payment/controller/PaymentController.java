
package com.ecommerce.payment.controller;

import com.ecommerce.common.api.ApiResponse;
import com.ecommerce.payment.dto.PaymentRequestDTO;
import com.ecommerce.payment.dto.PaymentResponseDTO;
import com.ecommerce.payment.entity.PaymentStatus;
import com.ecommerce.payment.service.PaymentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<ApiResponse<PaymentResponseDTO>> createPayment(
            @Valid @RequestBody PaymentRequestDTO requestDTO) {

        PaymentResponseDTO payment = paymentService.createPayment(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Payment created successfully", payment));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PaymentResponseDTO>>> getAllPayments() {

        List<PaymentResponseDTO> payments = paymentService.getAllPayments();

        return ResponseEntity.ok(
                new ApiResponse<>("Payments retrieved successfully", payments));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PaymentResponseDTO>> getPaymentById(
            @PathVariable Long id) {

        PaymentResponseDTO payment = paymentService.getPaymentById(id);

        return ResponseEntity.ok(
                new ApiResponse<>("Payment retrieved successfully", payment));
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<ApiResponse<PaymentResponseDTO>> getPaymentByOrderId(
            @PathVariable Long orderId) {

        PaymentResponseDTO payment = paymentService.getPaymentByOrderId(orderId);

        return ResponseEntity.ok(
                new ApiResponse<>("Payment retrieved successfully", payment));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<PaymentResponseDTO>> updatePaymentStatus(
            @PathVariable Long id,
            @RequestParam PaymentStatus status) {

        PaymentResponseDTO payment =
                paymentService.updatePaymentStatus(id, status);

        return ResponseEntity.ok(
                new ApiResponse<>("Payment status updated successfully", payment));
    }
}
