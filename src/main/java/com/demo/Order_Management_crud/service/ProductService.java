package com.demo.Order_Management_crud.service;

import com.demo.Order_Management_crud.dto.CategoryDto;
import com.demo.Order_Management_crud.dto.ProductDto;
import com.demo.Order_Management_crud.entity.Category;
import org.springframework.data.domain.Page;


import java.util.List;

public interface ProductService {

    ProductDto addProduct(ProductDto productDto);

    ProductDto getProductsById(Long id);

    Page<ProductDto> getAllProducts(int page, int size);

    ProductDto updateProductById(Long id,ProductDto productDto);

}
