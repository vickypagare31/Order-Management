package com.demo.Order_Management_crud.mapper;

import com.demo.Order_Management_crud.dto.OrderDto;
import com.demo.Order_Management_crud.dto.OrderItemDto;
import com.demo.Order_Management_crud.entity.Order;
import com.demo.Order_Management_crud.entity.OrderItem;
import com.demo.Order_Management_crud.entity.Product;
import com.demo.Order_Management_crud.entity.User;
import com.demo.Order_Management_crud.enums.Status;
import com.demo.Order_Management_crud.repository.ProductRepository;
import com.demo.Order_Management_crud.repository.UserRepository;
import org.springframework.stereotype.Component;

import java.lang.reflect.Array;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public OrderMapper(UserRepository userRepository, ProductRepository productRepository) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }


    public OrderDto entityToDto(Order order){
        OrderDto orderDto=new OrderDto();

        orderDto.setOrderId(order.getOrderId());
        orderDto.setOrderDate(LocalDateTime.now());
        orderDto.setTotalAmount(order.getTotalAmount());
        orderDto.setStatus(order.getStatus().toString());
        //orderDto.setUserId(order.getUser().getUserId());
        //orderItems

        if(order.getItems()!=null){
            List<OrderItemDto>itemDtoList=order.getItems()
                    .stream()
                    .map(OrderItemMapper::toDto)
                    .collect(Collectors.toList());
            orderDto.setItems(itemDtoList);
        }
        return orderDto;
    }

    public Order dtoToEntity(OrderDto orderDto){
        Order order=new Order();

        order.setOrderId(orderDto.getOrderId());
        order.setOrderDate(orderDto.getOrderDate());
        order.setStatus(Status.valueOf(orderDto.getStatus()));


//        //fetch user from repository
//        User user=userRepository.findByUserId()
//                .orElseThrow(()->new RuntimeException("User not found"));
//
//        order.setUser(user);

        ArrayList<OrderItem>items=new ArrayList<>();


        //Iterate over OrderItemDto
        for(OrderItemDto itemDto: orderDto.getItems()){
            Product product= productRepository.findById(itemDto.getProductId())
                    .orElseThrow(()->new RuntimeException("Product not found"));

            OrderItem item=new OrderItem();
            item.setProduct(product);

            item.setOrderItemQuantity(itemDto.getOrderItemQuantity());
            item.setOrderItemPrice(itemDto.getOderItemPrice());

            item.setOrder(order);

            items.add(item);
        }

        order.setItems(items);

        double total=items.stream()
                .mapToDouble(i-> i.getOrderItemQuantity()*i.getOrderItemPrice())
                .sum();
        order.setTotalAmount(total);

        return order;
    }
}
