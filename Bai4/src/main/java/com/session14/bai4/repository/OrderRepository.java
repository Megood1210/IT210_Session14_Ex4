package com.session14.bai4.repository;

import com.session14.bai4.entity.Order;
import com.session14.bai4.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByStatusAndExpireTimeBefore(
            OrderStatus status,
            LocalDateTime time
    );
}
