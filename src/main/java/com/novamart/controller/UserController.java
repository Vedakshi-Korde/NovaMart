package com.novamart.controller;

import com.novamart.entity.User;
import com.novamart.service.UserService;
import com.novamart.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    // 📝 REGISTER USER
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.registerUser(user);
    }

    // 🔐 LOGIN USER (returns JWT token)
   @PostMapping("/login")
public String login(@RequestBody User user) {

    User dbUser = userService.loginUser(user);

    if (dbUser != null) {
        return jwtUtil.generateToken(
                dbUser.getEmail(),
                dbUser.getRole().name()
        );
    }

    return "Invalid credentials";
}
}