package com.ecommerce.coupon.mapper;

import com.ecommerce.coupon.dto.CouponRequestDTO;
import com.ecommerce.coupon.dto.CouponResponseDTO;
import com.ecommerce.coupon.entity.Coupon;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CouponMapper {

    Coupon toCoupon(CouponRequestDTO requestDTO);

    CouponResponseDTO toResponse(Coupon coupon);
}