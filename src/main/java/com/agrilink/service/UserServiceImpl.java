package com.agrilink.service;

import com.agrilink.dao.UserDAO;
import com.agrilink.dao.UserDAOImpl;
import com.agrilink.model.User;
import com.agrilink.service.UserService;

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
