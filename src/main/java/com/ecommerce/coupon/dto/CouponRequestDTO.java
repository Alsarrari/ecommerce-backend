package com.ecommerce.coupon.dto;

import com.ecommerce.coupon.entity.DiscountType;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CouponRequestDTO {

    @NotBlank
    private String code;
    @NotNull
    private DiscountType discountType;
    @NotNull
    @Positive
    private BigDecimal discountValue;
    @NotNull
    private LocalDateTime expiryDate;
    @NotNull
    private Boolean active;
}