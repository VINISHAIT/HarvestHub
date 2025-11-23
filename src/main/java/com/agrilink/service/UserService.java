package com.agrilink.service;

import com.agrilink.model.User;

public interface UserService {
    boolean registerUser(User user);
    User loginUser(String email, String password);
    User getUserByEmail(String email);
}
