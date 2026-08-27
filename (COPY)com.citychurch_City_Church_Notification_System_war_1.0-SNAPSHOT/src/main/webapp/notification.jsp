<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.citychurch.model.User" %>
<%
    User authenticatedUser = (User) session.getAttribute("authenticatedUser");
    
    if (authenticatedUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    
    if (!"CHURCH_LEADER".equalsIgnoreCase(authenticatedUser.getRole())) {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
%>
        <!DOCTYPE html>
        <html>
        <head><title>403 Access Denied</title></head>
        <body style="font-family: Arial, sans-serif; margin: 50px;">
            <h2 style="color: red;">403 - Access Denied</h2>
            <p>Forbidden: Only Church Leaders are authorized to access this page.</p>
            <a href="home.jsp">Return to Home Page</a>
        </body>
        </html>
<%
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>City Church - Publish Notification</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f9; }
        .card { max-width: 500px; margin: 0 auto; padding: 20px; background: white; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        textarea { width: 100%; height: 100px; padding: 8px; box-sizing: border-box; }
        button { width: 100%; padding: 10px; background-color: #6f42c1; color: white; border: none; border-radius: 4px; cursor: pointer; }
    </style>
</head>
<body>
<div class="card">
    <h2>Leader Announcement Portal</h2>
    <form action="publishNotification" method="POST">
        <div class="form-group">
            <label for="announcement">Announcement Message:</label>
            <textarea id="announcement" name="announcement" placeholder="Enter service or event details..." required></textarea>
        </div>
        <button type="submit">Publish Announcement</button>
    </form>
    <p style="text-align: center;"><a href="home.jsp">Back to Home</a></p>
</div>
</body>
</html>