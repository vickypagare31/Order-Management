package com.demo.Order_Management_crud.mapper;

import com.demo.Order_Management_crud.dto.OrderItemDto;
import com.demo.Order_Management_crud.entity.OrderItem;
import com.demo.Order_Management_crud.entity.Product;
import com.demo.Order_Management_crud.repository.ProductRepository;
import org.springframework.stereotype.Component;

@Component
public class OrderItemMapper {

    private final ProductRepository productRepository;

    public OrderItemMapper(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public static OrderItemDto toDto(OrderItem orderItem){
        OrderItemDto orderItemDto=new OrderItemDto();

        orderItemDto.setOrderItemQuantity(orderItem.getOrderItemQuantity());
        orderItemDto.setOderItemPrice(orderItem.getOrderItemPrice());
        orderItemDto.setProductId(orderItem.getProduct().getProductId());

        return orderItemDto;
    }

    public OrderItem toEntity(OrderItemDto orderItemDto){
        OrderItem orderItem=new OrderItem();

        orderItem.setOrderItemQuantity(orderItemDto.getOrderItemQuantity());
        orderItem.setOrderItemPrice(orderItemDto.getOderItemPrice());

        Product product=new Product();
        product.setProductId(orderItemDto.getProductId());
        orderItem.setProduct(product);

//        Product product1=productRepository.findById(orderItemDto.getProductId())
//                .orElseThrow(()->new RuntimeException("Product not found"));
//          //need to make the method non static instead of using static use only OrderItem class name in place of static keyword

        //orderItem.setProduct(product1);
        return orderItem;
    }
}
