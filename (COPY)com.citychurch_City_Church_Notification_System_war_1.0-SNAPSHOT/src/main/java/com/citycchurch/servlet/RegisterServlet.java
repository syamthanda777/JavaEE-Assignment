package com.citychurch.servlet;

import com.citychurch.model.User;
import com.citychurch.store.UserStore;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        if (username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty() ||
            role == null || role.trim().isEmpty()) {
            
            request.setAttribute("error", "All fields are required!");
            request.getRequestDispatcher("registration.jsp").forward(request, response);
            return;
        }

        User newUser = new User(username.trim(), password, role.trim());

        boolean created = UserStore.addUser(newUser);

        if (created) {
            response.sendRedirect("login.jsp?registered=true");
        } else {
            request.setAttribute("error", "Username already exists. Please choose another.");
            request.getRequestDispatcher("registration.jsp").forward(request, response);
        }
    }
}