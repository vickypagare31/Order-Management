package com.demo.Order_Management_crud.controller;

import com.demo.Order_Management_crud.dto.OrderDto;
import com.demo.Order_Management_crud.entity.Order;
import com.demo.Order_Management_crud.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @PostMapping("/add-orders")
    public ResponseEntity<OrderDto>createOrders(@RequestBody OrderDto orderDto){
        log.info("Inside place-order method of OrderController");
        OrderDto savedOrders=orderService.placeOrder(orderDto);
        return  ResponseEntity.status(HttpStatus.CREATED).body(savedOrders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDto>getOrdersById(@PathVariable Long id){
        OrderDto order=orderService.getOrdersById(id);
        return ResponseEntity.status(HttpStatus.OK).body(order);

    }
    @GetMapping("/getAllOrders")
    public ResponseEntity<List<OrderDto>>getAllOrders(){
        List<OrderDto> orderDto=orderService.getAllOrders();
        return ResponseEntity.status(HttpStatus.OK).body(orderDto);
    }
}
