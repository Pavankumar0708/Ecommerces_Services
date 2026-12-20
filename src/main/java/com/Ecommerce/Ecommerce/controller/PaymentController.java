
package com.Ecommerce.Ecommerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Ecommerce.dto.PaymentRequest;
import com.Ecommerce.Ecommerce.entity.Payment;
import com.Ecommerce.Ecommerce.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/make")
    public Payment makePayment(@RequestBody PaymentRequest request) {
        return paymentService.makePayment(request);
    }

    @GetMapping("/all")
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }
}
