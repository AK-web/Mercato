package com.mercato.Mercato.Controller;

import com.mercato.Mercato.Model.User;
import com.mercato.Mercato.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/api/users")
    public List<User> getAllUsers() {
        // Logic to retrieve all users from the database or service
        return userService.featchAllUsers();
    }

    @PostMapping("/api/users")
    public String createUsers(@RequestBody User user) {
        userService.addUsers(user);
        return "User created successfully";
    }
}
