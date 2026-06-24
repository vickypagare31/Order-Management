package com.demo.Order_Management_crud.controller;

import com.demo.Order_Management_crud.dto.CategoryDto;
import com.demo.Order_Management_crud.service.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/addCategories")
    public ResponseEntity<String> addProductswithCtgs(@RequestBody CategoryDto categoryDto){
       categoryService.createCategory(categoryDto);
       return ResponseEntity.status(HttpStatus.CREATED).body("Categories and products added successfully");

    }

    @GetMapping("/getAllCategories")
    public ResponseEntity<Page<CategoryDto>>getAllCategories(@RequestParam(defaultValue = "0")int page, @RequestParam(defaultValue = "10")int size){
        Page<CategoryDto>categoriesDtoLst=categoryService.getAllCategoriesWithProducts(page,size);
        return ResponseEntity.status(HttpStatus.OK).body(categoriesDtoLst);
    }
}
