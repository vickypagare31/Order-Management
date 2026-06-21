package com.demo.Order_Management_crud.service;

import com.demo.Order_Management_crud.dto.UserDto;

import java.util.List;

public interface UserService {

    UserDto createUser(UserDto userDto);

    UserDto getUserById(Long id);

    List<UserDto>getAllUsers();

    UserDto updateUserById(Long id, UserDto userDto);

}
