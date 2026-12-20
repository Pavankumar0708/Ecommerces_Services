
package com.Ecommerce.Ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Ecommerce.Ecommerce.entity.Orders;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Long> {
}
