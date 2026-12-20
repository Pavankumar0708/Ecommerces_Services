
package com.Ecommerce.Ecommerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Ecommerce.dto.OrderRequest;
import com.Ecommerce.Ecommerce.entity.Orders;
import com.Ecommerce.Ecommerce.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/place")
    public Orders placeOrder(@RequestBody OrderRequest request) {
        return orderService.placeOrder(request);
    }

    @GetMapping("/all")
    public List<Orders> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public Orders getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }
}
