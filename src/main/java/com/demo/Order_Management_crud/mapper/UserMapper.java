package com.demo.Order_Management_crud.mapper;

import com.demo.Order_Management_crud.dto.OrderDto;
import com.demo.Order_Management_crud.dto.UserDto;
import com.demo.Order_Management_crud.entity.Order;
import com.demo.Order_Management_crud.entity.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserMapper {

    public static UserDto toDto(User user){
        UserDto userDto=new UserDto();
        userDto.setUserId(user.getUserId());
        userDto.setUserName(user.getUserName());
        userDto.setEmail(user.getEmail());

        List<OrderDto>orderDtoList=new ArrayList<>();

        for(Order order: user.getOrders()){
            OrderDto orderDto=new OrderDto();
            orderDto.setOrderId(order.getOrderId());
            orderDto.setOrderDate(orderDto.getOrderDate());
            orderDto.setTotalAmount(order.getTotalAmount());
            orderDto.setStatus(order.getStatus().toString());


            orderDtoList.add(orderDto);
        }

        userDto.setOrders(orderDtoList);
        return  userDto;
    }

    public static User toEntity(UserDto userDto){
        User user=new User();

        user.setUserId(userDto.getUserId());
        user.setUserName(userDto.getUserName());
        user.setEmail(userDto.getEmail());

        return user;
    }
}
