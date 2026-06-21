package com.demo.Order_Management_crud.service.impl;

import com.demo.Order_Management_crud.dto.CategoryDto;
import com.demo.Order_Management_crud.entity.Category;
import com.demo.Order_Management_crud.mapper.CategoryMapper;
import com.demo.Order_Management_crud.repository.CategoryRepository;
import com.demo.Order_Management_crud.service.CategoryService;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }


    @Override
    public CategoryDto createProductCtg(CategoryDto ctgDto) {
        Category category=categoryMapper.dtoToEnt(ctgDto);
        Category savedCtg=categoryRepository.save(category);

        return categoryMapper.entToDto(savedCtg);
    }
}
