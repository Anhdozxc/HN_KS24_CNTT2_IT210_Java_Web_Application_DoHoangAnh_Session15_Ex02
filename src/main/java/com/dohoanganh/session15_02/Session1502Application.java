package com.dohoanganh.session15_02;

import com.dohoanganh.session15_02.entity.Order;
import com.dohoanganh.session15_02.entity.OrderStatus;
import com.dohoanganh.session15_02.repository.OrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Session1502Application {

    public static void main(String[] args) {
        SpringApplication.run(Session1502Application.class, args);
    }

    @Bean
    CommandLineRunner initData(OrderRepository orderRepository) {
        return args -> {
            // Chỉ tạo dữ liệu mẫu khi bảng đang rỗng để tránh trùng dữ liệu mỗi lần restart
            if (orderRepository.count() == 0) {
                orderRepository.save(new Order("Nguyễn Văn A", OrderStatus.PROCESSING));
                orderRepository.save(new Order("Trần Thị B", OrderStatus.DELIVERED));
                orderRepository.save(new Order("Lê Văn C", OrderStatus.PROCESSING));
            }
        };
    }
}
