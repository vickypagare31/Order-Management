package com.demo.Order_Management_crud.service;

import com.demo.Order_Management_crud.dto.OrderDto;

import java.util.List;

public interface OrderService {

    OrderDto placeOrder(OrderDto orderDto);

    OrderDto getOrdersById(Long id);

    List<OrderDto>getAllOrders();

    //OrderDto updateOrdersById(Long id, OrderDto orderDto);
}
