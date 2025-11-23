package com.agrilink.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.agrilink.model.User;
import com.agrilink.service.UserService;
import com.agrilink.service.UserServiceImpl;

@WebServlet("/login")
public class LoginController extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        User user = userService.loginUser(email, password);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            System.out.println("✅ Login success: " + user.getName());
            response.sendRedirect("jsp/dashboard.jsp");
        } else {
            System.out.println("❌ Login failed for email: " + email);
            request.setAttribute("error", "Invalid email or password!");
            request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
        }
    }
}
