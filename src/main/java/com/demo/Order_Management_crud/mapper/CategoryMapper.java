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


    public CategoryDto entToDto(Category ctg){

        CategoryDto ctgDto=new CategoryDto();

        ctgDto.setCtgName(ctg.getCtgName());

        List<CategoryDto>subCtgList=new ArrayList<>();
        if(ctg.getSubCategory()!=null){
            for(Category subCtg:ctg.getSubCategory()){
                CategoryDto subDto=new CategoryDto();

                subDto.setCtgName(subCtg.getCtgName());
                if(subCtg.getParentCategory()!=null){
                    subDto.setParentCategoryId(subCtg.getParentCategory().getCategoryId());
                }
                subCtgList.add(subDto);

                List<ProductDto>prodList=new ArrayList<>();
                if(subCtg.getProducts()!=null){
                    for(Product product:subCtg.getProducts()){
                        ProductDto productDto=new ProductDto();
                        productDto.setProductName(product.getProductName());
                        productDto.setProductPrice(product.getProductPrice());
                        productDto.setStock(product.getStock());
                        prodList.add(productDto);
                    }
                    subDto.setProductDtoList(prodList);
                }
            }

        }


        ctgDto.setSubCategories(subCtgList);
        return ctgDto;

    }

    public Category dtoToEnt(CategoryDto ctgDto){
        Category ctg=new Category();

        List<Category>subCtgList=new ArrayList<>();
        ctg.setCtgName(ctgDto.getCtgName());
       if(ctgDto.getSubCategories()!=null){
           for(CategoryDto subCtg: ctgDto.getSubCategories()){

               Category subCategory=new Category();
               subCategory.setCtgName(subCtg.getCtgName());
               subCategory.setParentCategory(ctg);
               //subCtgList.add(subCategory);

               List<Product>prodList=new ArrayList<>();
               if(subCtg.getProductDtoList()!=null){
                   for(ProductDto prodDtls: subCtg.getProductDtoList()){

                       Product product=new Product();
                       product.setProductName(prodDtls.getProductName());
                       product.setProductPrice(prodDtls.getProductPrice());
                       product.setStock(prodDtls.getStock());
                       product.setCategory(subCategory);
                       prodList.add(product);
                   }
               }
               subCategory.setProducts(prodList);
               subCtgList.add(subCategory);
           }
       }

        ctg.setSubCategory(subCtgList);
        return ctg;
    }
}
