package com.novamart.service;

import com.novamart.entity.User;

public interface UserService {

    User registerUser(User user);

    // String loginUser(User user);
    public User loginUser(User user);
 }