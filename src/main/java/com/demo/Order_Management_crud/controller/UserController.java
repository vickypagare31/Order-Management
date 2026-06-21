package com.demo.Order_Management_crud.controller;

import com.demo.Order_Management_crud.dto.UserDto;
import com.demo.Order_Management_crud.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create-user")
    public ResponseEntity<UserDto>createNewUser(@RequestBody UserDto userDto){
        UserDto saveUser=userService.createUser(userDto);
        return  ResponseEntity.status(HttpStatus.CREATED).body(saveUser);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto>getUserById(@PathVariable Long id){
        UserDto userDto=userService.getUserById(id);
        return ResponseEntity.status(HttpStatus.OK).body(userDto);
    }

    @GetMapping()
    public ResponseEntity<List<UserDto>> getAllUsers(){
        List<UserDto>userDtos=userService.getAllUsers();
        return ResponseEntity.ok(userDtos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto>updateUserById(@PathVariable Long id, @RequestBody UserDto userDto){
        UserDto updatedUser=userService.updateUserById(id, userDto);
        return ResponseEntity.ok(updatedUser);
    }
}
