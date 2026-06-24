package com.demo.Order_Management_crud.mapper;

import com.demo.Order_Management_crud.dto.CategoryDto;
import com.demo.Order_Management_crud.dto.ProductDto;
import com.demo.Order_Management_crud.entity.Category;
import com.demo.Order_Management_crud.entity.Product;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CategoryMapper {

    /*
     * ==========================
     * DTO -> ENTITY
     * ==========================
     */

    public Category dtoToEnt(CategoryDto dto) {
        return dtoToEnt(dto, null);
    }

    private Category dtoToEnt(CategoryDto dto, Category parent) {

        Category category = new Category();

        category.setCtgName(dto.getCtgName());
        category.setParentCategory(parent);

        /*
         * Products
         */
        List<Product> products = new ArrayList<>();

        if (dto.getProductDtoList() != null) {

            for (ProductDto productDto : dto.getProductDtoList()) {

                Product product = new Product();

                product.setProductName(productDto.getProductName());
                product.setProductPrice(productDto.getProductPrice());
                product.setStock(productDto.getStock());

                product.setCategory(category);

                products.add(product);
            }
        }

        category.setProducts(products);

        /*
         * Child Categories
         */
        List<Category> children = new ArrayList<>();

        if (dto.getSubCategories() != null) {

            for (CategoryDto childDto : dto.getSubCategories()) {

                Category child = dtoToEnt(childDto, category);

                children.add(child);
            }
        }

        category.setSubCategory(children);

        return category;
    }

    /*
     * ==========================
     * ENTITY -> DTO
     * ==========================
     */

    public CategoryDto entToDto(Category category) {
        return entToDtoRecursive(category);
    }

    private CategoryDto entToDtoRecursive(Category category) {

        CategoryDto dto = new CategoryDto();

        dto.setCtgName(category.getCtgName());

        if (category.getParentCategory() != null) {
            dto.setParentCategoryId(
                    category.getParentCategory().getCategoryId()
            );
        }

        System.out.println("--------------------------------");
        System.out.println("Category : " + category.getCtgName());
        System.out.println("Products in entity : " + category.getProducts().size());

        /*
         * Products
         */
        List<ProductDto> productDtos = new ArrayList<>();

        if (category.getProducts() != null) {

            for (Product product : category.getProducts()) {

                ProductDto pd = new ProductDto();

                pd.setProductName(product.getProductName());
                pd.setProductPrice(product.getProductPrice());
                pd.setStock(product.getStock());

                productDtos.add(pd);
            }
        }

        dto.setProductDtoList(productDtos);

        /*
         * Child Categories
         */
        List<CategoryDto> childDtos = new ArrayList<>();

        if (category.getSubCategory() != null) {

            for (Category child : category.getSubCategory()) {

                childDtos.add(
                        entToDtoRecursive(child)
                );
            }
        }

        dto.setSubCategories(childDtos);

        return dto;
    }
}
