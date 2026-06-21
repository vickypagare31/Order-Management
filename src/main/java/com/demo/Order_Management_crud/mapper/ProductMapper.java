package com.demo.Order_Management_crud.mapper;

import com.demo.Order_Management_crud.dto.ProductDto;
import com.demo.Order_Management_crud.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public static ProductDto toDto(Product product){
        ProductDto productDto=new ProductDto();


        productDto.setProductName(product.getProductName());
        productDto.setProductPrice(product.getProductPrice());
        productDto.setStock(product.getStock());

        return productDto;
    }

    public static Product toEntity(ProductDto productDto){
        Product product =new Product();


        product.setProductName(productDto.getProductName());
        product.setProductPrice(productDto.getProductPrice());
        product.setStock(productDto.getStock());

        return product;
    }
}
