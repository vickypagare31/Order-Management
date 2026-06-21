package com.demo.Order_Management_crud.controller;

import com.demo.Order_Management_crud.dto.CategoryDto;
import com.demo.Order_Management_crud.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/addCategories")
    public ResponseEntity<CategoryDto> addProductswithCtgs(@RequestBody CategoryDto categoryDto){
       CategoryDto savedCtg= categoryService.createProductCtg(categoryDto);
       return ResponseEntity.status(HttpStatus.CREATED).body(savedCtg);

    }
}
