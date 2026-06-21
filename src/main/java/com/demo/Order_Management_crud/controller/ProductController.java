package com.demo.Order_Management_crud.controller;

import com.demo.Order_Management_crud.dto.ProductDto;
import com.demo.Order_Management_crud.entity.Product;
import com.demo.Order_Management_crud.service.ProductService;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/add-products")
    public ResponseEntity<ProductDto>addProducts(@RequestBody ProductDto productDto){
        ProductDto savedProducts=productService.addProduct(productDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProducts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto>getProductsById(@PathVariable Long id){
        ProductDto products=productService.getProductsById(id);
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @GetMapping("/getAllProducts")
    public ResponseEntity<Page<ProductDto>>getAllProducts(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size){
        Page<ProductDto>productDtoList=productService.getAllProducts(page,size);
        return ResponseEntity.status(HttpStatus.OK).body(productDtoList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto>updateProductsById(@PathVariable Long id, @RequestBody ProductDto productDto){
        ProductDto products=productService.updateProductById(id, productDto);
        return ResponseEntity.ok(products);
    }
}
