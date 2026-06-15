package com.novamart.service;

import com.novamart.entity.User;
import com.novamart.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.security.Key;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    private Key key = Keys.hmacShaKeyFor(
        "mysecretkeymysecretkeymysecretkey123456".getBytes()
    );

    @Override
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    // @Override
    // public String loginUser(User user) {

    //     User dbUser = userRepository.findByEmail(user.getEmail())
    //             .orElse(null);

    //     if (dbUser != null &&
    //         dbUser.getPassword().equals(user.getPassword())) {

    //         return "Login successful as " + dbUser.getRole();
    //     }

    //     return "Invalid credentials";
    // }

    @Override
public User loginUser(User user) {

    return userRepository.findByEmail(user.getEmail())
            .filter(dbUser ->
                    dbUser.getPassword().equals(user.getPassword()))
            .orElse(null);
}
}

