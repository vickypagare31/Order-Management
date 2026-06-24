package com.demo.Order_Management_crud.repository;

import com.demo.Order_Management_crud.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Page<Category> findByParentCategoryIsNull(Pageable pageable);

    Optional<Category> findByCtgNameAndParentCategoryIsNull(String ctgName);

    Optional<Category> findByCtgNameAndParentCategory(String ctgName, Category parentCategory);
}
