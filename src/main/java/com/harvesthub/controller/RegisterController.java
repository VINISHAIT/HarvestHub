package com.harvesthub.controller;

import java.io.IOException;
import java.time.LocalDateTime;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.harvesthub.model.User;
import com.harvesthub.service.UserService;
import com.harvesthub.service.UserServiceImpl;

@WebServlet("/register")
public class RegisterController extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        // Simple validation
        if (name == null || email == null || password == null || role == null
                || name.isEmpty() || email.isEmpty() || password.isEmpty() || role.isEmpty()) {
            request.setAttribute("error", "All fields are required!");
            request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
            return;
        }

        // Check if user already exists
        if (userService.getUserByEmail(email) != null) {
            request.setAttribute("error", "Email already registered!");
            request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
            return;
        }

        // Create new user
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password); // Optional: hash password
        user.setRole(role);
        user.setCreatedAt(LocalDateTime.now());

        boolean isRegistered = userService.registerUser(user);
        if (isRegistered) {
            response.sendRedirect("jsp/login.jsp"); // redirect to login page
        } else {
            request.setAttribute("error", "Registration failed. Try again!");
            request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
        }
    }
}
