
package com.ecommerce.coupon.service;

import com.ecommerce.common.exception.DuplicateCouponException;
import com.ecommerce.common.exception.ResourceNotFoundException;
import com.ecommerce.coupon.dto.CouponRequestDTO;
import com.ecommerce.coupon.dto.CouponResponseDTO;
import com.ecommerce.coupon.entity.Coupon;
import com.ecommerce.coupon.mapper.CouponMapper;
import com.ecommerce.coupon.repository.CouponRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepository;
    private final CouponMapper couponMapper;

    @Transactional
    public CouponResponseDTO addCoupon(CouponRequestDTO requestDTO) {

        if (couponRepository.existsByCode(requestDTO.getCode())) {
            throw new DuplicateCouponException("Coupon code already exists");
        }

        Coupon coupon = couponMapper.toCoupon(requestDTO);

        Coupon savedCoupon = couponRepository.save(coupon);

        return couponMapper.toResponse(savedCoupon);
    }

    @Transactional(readOnly = true)
    public List<CouponResponseDTO> getAllCoupons() {

        return couponRepository.findAll()
                .stream()
                .map(couponMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CouponResponseDTO getCouponById(Long id) {

        Coupon coupon = couponRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Coupon not found"));

        return couponMapper.toResponse(coupon);
    }

    @Transactional(readOnly = true)
    public CouponResponseDTO getCouponByCode(String code) {

        Coupon coupon = couponRepository.findByCode(code)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Coupon not found"));

        return couponMapper.toResponse(coupon);
    }

    @Transactional
    public CouponResponseDTO updateCoupon(Long id, CouponRequestDTO requestDTO) {

        Coupon coupon = couponRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Coupon not found"));

        if (!coupon.getCode().equals(requestDTO.getCode())
                && couponRepository.existsByCode(requestDTO.getCode())) {
            throw new DuplicateCouponException("Coupon code already exists");
        }

        coupon.setCode(requestDTO.getCode());
        coupon.setDiscountType(requestDTO.getDiscountType());
        coupon.setDiscountValue(requestDTO.getDiscountValue());
        coupon.setExpiryDate(requestDTO.getExpiryDate());
        coupon.setActive(requestDTO.getActive());

        Coupon updatedCoupon = couponRepository.save(coupon);

        return couponMapper.toResponse(updatedCoupon);
    }

    @Transactional
    public void deleteCoupon(Long id) {

        Coupon coupon = couponRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Coupon not found"));

        couponRepository.delete(coupon);
    }
}
