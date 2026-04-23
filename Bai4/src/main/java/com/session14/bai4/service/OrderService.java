package com.session14.bai4.service;

import com.session14.bai4.entity.Order;
import com.session14.bai4.entity.OrderStatus;
import com.session14.bai4.entity.Product;
import com.session14.bai4.repository.OrderRepository;
import com.session14.bai4.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final ProductRepository productRepo;
    private final OrderRepository orderRepo;

    @Transactional
    public String checkout(Long productId, int quantity) {
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

        if (product.getStock() < quantity) {
            return "Hết hàng";
        }

        product.setStock(product.getStock() - quantity);

        Order order = new Order();
        order.setProduct(product);
        order.setQuantity(quantity);
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());
        order.setExpireTime(LocalDateTime.now().plusMinutes(15));

        orderRepo.save(order);

        return "Đã giữ hàng 15 phút";
    }

    @Transactional
    public void completePayment(Long orderId) {
        Order order = orderRepo.findById(orderId)
                .orElseThrow();

        if (order.getStatus() != OrderStatus.PENDING) return;

        order.setStatus(OrderStatus.PAID);
    }

    @Transactional
    public void cancelOrder(Order order) {
        Product product = order.getProduct();

        product.setStock(product.getStock() + order.getQuantity());

        order.setStatus(OrderStatus.CANCELLED);
    }
}