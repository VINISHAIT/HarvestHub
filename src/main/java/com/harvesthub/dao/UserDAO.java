package com.harvesthub.dao;

import com.harvesthub.model.User;

public interface UserDAO {
    boolean registerUser(User user);
    User validateUser(String email, String password);
    User getUserByEmail(String email);
}
