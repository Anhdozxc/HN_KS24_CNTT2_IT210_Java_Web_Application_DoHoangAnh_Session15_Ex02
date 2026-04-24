package com.dohoanganh.session15_02.controller;

import com.dohoanganh.session15_02.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/")
    public String showCancelPage(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        return "order-cancel";
    }

    @PostMapping("/orders/cancel")
    public String cancelOrder(@RequestParam("orderId") Long orderId, Model model) {
        // Gọi service để xử lý đủ validate + nghiệp vụ hủy
        String message = orderService.cancelFraudulentOrder(orderId);
        model.addAttribute("message", message);
        model.addAttribute("orders", orderService.getAllOrders());
        return "order-cancel";
    }
}

