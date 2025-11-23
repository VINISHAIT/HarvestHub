package com.harvesthub.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/logout")
public class LogoutController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Invalidate the session to logout the user
        HttpSession session = request.getSession(false); // false → don't create if not exists
        if (session != null) {
            session.invalidate();
        }

        // Redirect to login page after logout
        response.sendRedirect(request.getContextPath() + "/login");
    }
}
