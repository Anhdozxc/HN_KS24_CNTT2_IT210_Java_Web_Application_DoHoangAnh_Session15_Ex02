package com.dohoanganh.session15_02.service;

import com.dohoanganh.session15_02.entity.Order;
import com.dohoanganh.session15_02.entity.OrderStatus;
import com.dohoanganh.session15_02.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public String cancelFraudulentOrder(Long orderId) {
        // Chặn dữ liệu bẩn: mã đơn âm là không hợp lệ
        if (orderId == null || orderId <= 0) {
            return "orderId không hợp lệ. Vui lòng nhập số dương.";
        }

        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) {
            return "Không tìm thấy đơn hàng với mã: " + orderId;
        }

        // Đơn đã giao thành công thì không cho hủy theo nghiệp vụ
        if (order.getStatus() == OrderStatus.DELIVERED) {
            return "Không thể hủy đơn đã giao thành công (DELIVERED).";
        }

        if (order.getStatus() == OrderStatus.CANCELLED) {
            return "Đơn hàng này đã ở trạng thái CANCELLED trước đó.";
        }

        int updatedRows = orderRepository.cancelFraudulentOrder(orderId);

        // Nếu UPDATE trả về 1 nghĩa là đã cập nhật thành công 1 bản ghi
        if (updatedRows > 0) {
            return "Hủy đơn hàng thành công.";
        }

        return "Không hủy được đơn hàng. Vui lòng thử lại.";
    }
}

