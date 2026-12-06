
package com.ecommerce.coupon.controller;

import com.ecommerce.common.api.ApiResponse;
import com.ecommerce.coupon.dto.CouponRequestDTO;
import com.ecommerce.coupon.dto.CouponResponseDTO;
import com.ecommerce.coupon.service.CouponService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coupons")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;

    @PostMapping
    public ResponseEntity<ApiResponse<CouponResponseDTO>> addCoupon(
            @Valid @RequestBody CouponRequestDTO requestDTO) {

        CouponResponseDTO response = couponService.addCoupon(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Coupon created successfully", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CouponResponseDTO>>> getAllCoupons() {

        List<CouponResponseDTO> coupons = couponService.getAllCoupons();

        return ResponseEntity.ok(
                new ApiResponse<>("Coupons retrieved successfully", coupons));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CouponResponseDTO>> getCouponById(
            @PathVariable Long id) {

        CouponResponseDTO coupon = couponService.getCouponById(id);

        return ResponseEntity.ok(
                new ApiResponse<>("Coupon retrieved successfully", coupon));
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ApiResponse<CouponResponseDTO>> getCouponByCode(
            @PathVariable String code) {

        CouponResponseDTO coupon = couponService.getCouponByCode(code);

        return ResponseEntity.ok(
                new ApiResponse<>("Coupon retrieved successfully", coupon));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CouponResponseDTO>> updateCoupon(
            @PathVariable Long id,
            @Valid @RequestBody CouponRequestDTO requestDTO) {

        CouponResponseDTO coupon = couponService.updateCoupon(id, requestDTO);

        return ResponseEntity.ok(
                new ApiResponse<>("Coupon updated successfully", coupon));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCoupon(
            @PathVariable Long id) {

        couponService.deleteCoupon(id);

        return ResponseEntity.ok(
                new ApiResponse<>("Coupon deleted successfully", null));
    }
}
