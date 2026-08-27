package com.citychurch.servlet;

import com.citychurch.jms.NotificationPublisher;

import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/publishNotification")
public class PublishServlet extends HttpServlet {

    @EJB
    private NotificationPublisher publisher;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String announcement = request.getParameter("announcement");
        if (announcement != null && !announcement.trim().isEmpty()) {
            publisher.publishNotification(announcement.trim());
        }
        response.sendRedirect("home.jsp");
    }
}