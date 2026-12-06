package com.ecommerce.order.repository;

import com.ecommerce.order.entity.Order;
import com.ecommerce.order.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long> {

    List<Order> findByCustomerId(Long customerId);


    List<Order> findByStatus(OrderStatus status);


    List<Order> findByCustomerIdAndStatus(Long customerId, OrderStatus status);


    List<Order> findByCouponId(Long couponId);


    boolean existsByCustomerId(Long customerId);
}
