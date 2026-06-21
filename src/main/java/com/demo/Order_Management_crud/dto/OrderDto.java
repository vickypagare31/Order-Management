package com.demo.Order_Management_crud.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderDto {

    private Long orderId;

    private LocalDateTime orderDate;

    private Double totalAmount;

    private String status;

   // private Long userId;

    private List<OrderItemDto>items;
}
