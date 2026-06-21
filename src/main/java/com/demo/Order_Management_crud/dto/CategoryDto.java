package com.demo.Order_Management_crud.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CategoryDto {

    private String ctgName;

    private Long parentCategoryId;

    private List<CategoryDto>subCategories;
    private List<ProductDto>productDtoList;
}
