package org.example.airplaneticketsystem.controller;

import jakarta.persistence.GeneratedValue;
import lombok.RequiredArgsConstructor;
import org.example.airplaneticketsystem.dto.UserRequestDto;
import org.example.airplaneticketsystem.dto.UserResponseDto;
import org.example.airplaneticketsystem.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/{theId}")
    public UserResponseDto getUserById(@PathVariable Long theId){
        return userService.getUserById(theId);
    }

    @PostMapping
    public void addUser(@RequestBody UserRequestDto dto){
        userService.addUser(dto);
    }
}