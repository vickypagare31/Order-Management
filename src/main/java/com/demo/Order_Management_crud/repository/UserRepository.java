package com.demo.Order_Management_crud.repository;

import com.demo.Order_Management_crud.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User>findByUserId(Long userId);

}
