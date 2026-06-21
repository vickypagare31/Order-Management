package com.demo.Order_Management_crud.service.impl;

import com.demo.Order_Management_crud.dto.CategoryDto;
import com.demo.Order_Management_crud.dto.ProductDto;
import com.demo.Order_Management_crud.dto.UserDto;
import com.demo.Order_Management_crud.entity.Category;
import com.demo.Order_Management_crud.entity.Product;
import com.demo.Order_Management_crud.entity.User;
import com.demo.Order_Management_crud.exception.ProductNotFoundException;
import com.demo.Order_Management_crud.mapper.CategoryMapper;
import com.demo.Order_Management_crud.mapper.ProductMapper;
import com.demo.Order_Management_crud.mapper.UserMapper;
import com.demo.Order_Management_crud.repository.ProductRepository;
import com.demo.Order_Management_crud.service.ProductService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CategoryMapper categoryMapper;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper, CategoryMapper categoryMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.categoryMapper = categoryMapper;
    }


    @Override
    public ProductDto addProduct(ProductDto productDto) {
        Product product = ProductMapper.toEntity(productDto);
        Product savedProduct=productRepository.save(product);
        return ProductMapper.toDto(savedProduct);
    }

    @Override
    public ProductDto getProductsById(Long id) {
       Product products=productRepository.findById(id)
               .orElseThrow(()->new ProductNotFoundException("Product not found for this ID: "+id));
       return ProductMapper.toDto(products);
    }

    @Override
    public Page<ProductDto> getAllProducts(int page, int size) {
        Pageable pageable= PageRequest.of(page,size);
        Page<Product>productPage=productRepository.findAll(pageable);
        return productPage.map(ProductMapper::toDto);
    }

    @Override
    public ProductDto updateProductById(Long id, ProductDto productDto) {
        Product products=productRepository.findById(id)
                .orElseThrow(()->new ProductNotFoundException("Product not found for this ID: "+id));
        products.setProductName(productDto.getProductName());
        products.setProductPrice(productDto.getProductPrice());
        Product updatedProducts=productRepository.save(products);
        return ProductMapper.toDto(updatedProducts);
    }


}
