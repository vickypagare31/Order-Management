package com.demo.Order_Management_crud.service.impl;

import com.demo.Order_Management_crud.dto.CategoryDto;
import com.demo.Order_Management_crud.dto.ProductDto;
import com.demo.Order_Management_crud.entity.Category;
import com.demo.Order_Management_crud.entity.Product;
import com.demo.Order_Management_crud.mapper.CategoryMapper;
import com.demo.Order_Management_crud.repository.CategoryRepository;
import com.demo.Order_Management_crud.repository.ProductRepository;
import com.demo.Order_Management_crud.service.CategoryService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final ProductRepository productRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository, CategoryMapper categoryMapper, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
        this.productRepository = productRepository;
    }




    @Override
    @Transactional
    public CategoryDto createCategory(CategoryDto dto) {

        System.out.println("==============================");
        System.out.println("createCategory called");
        System.out.println("==============================");

        saveCategoryTree(dto, null);
        return dto;
    }


    private Category saveCategoryTree(
            CategoryDto dto,
            Category parent) {

        Category category;

        System.out.println(
                "Saving Category : "
                        + dto.getCtgName()
                        + " Parent : "
                        + (parent == null ? "ROOT" : parent.getCtgName())
        );

        //Root Categories
        if (parent == null) {

            category = categoryRepository
                    .findByCtgNameAndParentCategoryIsNull(dto.getCtgName())
                    .orElseGet(() -> {

                        Category newCategory = new Category();
                        newCategory.setCtgName(dto.getCtgName());

                        return categoryRepository.save(newCategory);
                    });

        } else {

            category = categoryRepository
                    .findByCtgNameAndParentCategory(
                            dto.getCtgName(),
                            parent)
                    .orElseGet(() -> {

                        Category newCategory = new Category();
                        newCategory.setCtgName(dto.getCtgName());
                        newCategory.setParentCategory(parent);

                        return categoryRepository.save(newCategory);
                    });
        }

        // save products
        if (dto.getProductDtoList() != null) {

            for (ProductDto pd : dto.getProductDtoList()) {

                System.out.println("Saving Product : "
                        + pd.getProductName()
                        + " Category : "
                        + category.getCtgName());

                Product product = new Product();

                product.setProductName(pd.getProductName());
                product.setProductPrice(pd.getProductPrice());
                product.setStock(pd.getStock());
                product.setCategory(category);

                productRepository.save(product);
            }
        }

        //Child Categories
        if(dto.getSubCategories()!=null){
            for(CategoryDto childDto:dto.getSubCategories()){
                saveCategoryTree(childDto, category);
            }
        }
        return category;

    }




    @Override
    public Page<CategoryDto> getAllCategoriesWithProducts(int page, int size) {
        Pageable pageable= PageRequest.of(page, size);
        Page<Category>categoryPage=categoryRepository.findByParentCategoryIsNull(pageable);

        return categoryPage.map(categoryMapper::entToDto);
    }
}
