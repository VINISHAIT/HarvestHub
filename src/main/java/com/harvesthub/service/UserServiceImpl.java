package com.harvesthub.service;

import com.harvesthub.dao.UserDAO;
import com.harvesthub.dao.UserDAOImpl;
import com.harvesthub.model.User;
import com.harvesthub.service.UserService;

public class UserServiceImpl implements UserService {

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    public boolean registerUser(User user) {
        if (user.getEmail() == null || user.getPassword() == null) {
            return false;
        }
        return userDAO.registerUser(user);
    }

    @Override
    public User loginUser(String email, String password) {
        return userDAO.validateUser(email, password);
    }

    @Override
    public User getUserByEmail(String email) {
        return userDAO.getUserByEmail(email);
    }
}
