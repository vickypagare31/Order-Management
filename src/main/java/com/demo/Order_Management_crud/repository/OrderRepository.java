package com.demo.Order_Management_crud.repository;

import com.demo.Order_Management_crud.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order>findByOrderId(Long id);

}
