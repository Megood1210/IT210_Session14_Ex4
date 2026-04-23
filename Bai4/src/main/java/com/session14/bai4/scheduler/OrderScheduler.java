package com.session14.bai4.scheduler;

import com.session14.bai4.entity.Order;
import com.session14.bai4.entity.OrderStatus;
import com.session14.bai4.repository.OrderRepository;
import com.session14.bai4.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderScheduler {
    private final OrderRepository orderRepo;
    private final OrderService orderService;

    @Scheduled(fixedRate = 60000)
    public void releaseExpiredOrders() {
        List<Order> expiredOrders = orderRepo.findByStatusAndExpireTimeBefore(OrderStatus.PENDING, LocalDateTime.now());

        for (Order o : expiredOrders) {
            orderService.cancelOrder(o);
            System.out.println("Đã hoàn kho đơn: " + o.getId());
        }
    }
}