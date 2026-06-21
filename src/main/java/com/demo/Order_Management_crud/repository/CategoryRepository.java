package com.demo.Order_Management_crud.repository;

import com.demo.Order_Management_crud.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {


}
