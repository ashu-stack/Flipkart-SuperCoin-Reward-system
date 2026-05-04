package com.example.rewardSystem.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.rewardSystem.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

    UserService userService;


}
