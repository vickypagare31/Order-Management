package com.demo.Order_Management_crud.service.impl;

import com.demo.Order_Management_crud.controller.UserController;
import com.demo.Order_Management_crud.dto.OrderDto;
import com.demo.Order_Management_crud.entity.Order;
import com.demo.Order_Management_crud.exception.OrderNotFoundException;
import com.demo.Order_Management_crud.mapper.OrderMapper;
import com.demo.Order_Management_crud.repository.OrderRepository;
import com.demo.Order_Management_crud.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public OrderServiceImpl(OrderRepository orderRepository, OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
    }


    @Override
    public OrderDto placeOrder(OrderDto orderDto) {
        log.info("Inside placeOrder method of OrderServiceImpl");
        Order order= orderMapper.dtoToEntity(orderDto);
        Order savedOrders = orderRepository.save(order);
        return orderMapper.entityToDto(savedOrders);

    }

    @Override
    public OrderDto getOrdersById(Long id) {
        Order orders=orderRepository.findByOrderId(id)
                .orElseThrow(()->new RuntimeException("Orders not found for this ID:"));

        return orderMapper.entityToDto(orders);
    }

    @Override
    public List<OrderDto> getAllOrders() {
        List<Order>orderList=orderRepository.findAll()
                .stream().sorted(Comparator.comparing(Order::getTotalAmount))
                .collect(Collectors.toList());

        return orderList.stream()
                .map(orderMapper::entityToDto)
                .collect(Collectors.toList());
    }


}
