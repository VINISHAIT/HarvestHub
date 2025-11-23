package com.harvesthub.service;

import com.harvesthub.model.User;

public interface UserService {
    boolean registerUser(User user);
    User loginUser(String email, String password);
    User getUserByEmail(String email);
}
