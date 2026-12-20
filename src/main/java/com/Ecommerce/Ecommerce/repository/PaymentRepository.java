
package com.Ecommerce.Ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Ecommerce.Ecommerce.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
