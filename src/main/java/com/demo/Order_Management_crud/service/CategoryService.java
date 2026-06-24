package com.demo.Order_Management_crud.service;

import com.demo.Order_Management_crud.dto.CategoryDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CategoryService {

    //CategoryDto createProductCtg(CategoryDto ctgDto);

    CategoryDto createCategory(CategoryDto dto);
    Page<CategoryDto> getAllCategoriesWithProducts(int page, int size);
}
