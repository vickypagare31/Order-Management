package com.demo.Order_Management_crud.service.impl;

import com.demo.Order_Management_crud.dto.UserDto;
import com.demo.Order_Management_crud.entity.User;
import com.demo.Order_Management_crud.exception.UserNotFoundException;
import com.demo.Order_Management_crud.mapper.UserMapper;
import com.demo.Order_Management_crud.repository.UserRepository;
import com.demo.Order_Management_crud.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }
//Create User
    @Override
    public UserDto createUser(UserDto userDto) {
        User user=UserMapper.toEntity(userDto);
        User savedUser=userRepository.save(user);
        return UserMapper.toDto(savedUser);
    }

    @Override
    public UserDto getUserById(Long id) {
    User user=userRepository.findByUserId(id)
            .orElseThrow(()->new UserNotFoundException("User not found with Id:"+id));
        return userMapper.toDto(user);
    }

    @Override
    public List<UserDto> getAllUsers() {
       return userRepository.findAll()
               .stream()
               .map(UserMapper::toDto)
               .collect(Collectors.toList());
    }

    @Override
    public UserDto updateUserById(Long id, UserDto userDto) {

        User user=userRepository.findByUserId(id)
                        .orElseThrow(()->new UserNotFoundException("User not found with ID: "+id));
        user.setUserName(userDto.getUserName());
        user.setEmail(userDto.getEmail());
        User updatedUser=userRepository.save(user);

        return UserMapper.toDto(updatedUser);
    }
}
