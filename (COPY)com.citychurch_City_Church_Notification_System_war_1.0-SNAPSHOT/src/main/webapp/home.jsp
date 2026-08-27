<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.citychurch.model.User" %>
<%
    User authenticatedUser = (User) session.getAttribute("authenticatedUser");
    if (authenticatedUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>City Church - Home</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f9; }
        .container { max-width: 600px; margin: 0 auto; background: white; padding: 25px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        .header { display: flex; justify-content: space-between; align-items: center; border-bottom: 2px solid #ddd; padding-bottom: 10px; }
        .notification-box { margin-top: 20px; padding: 10px; background-color: #d4edda; color: #155724; border-radius: 4px; }
        .announcement-list { margin-top: 15px; padding-left: 0; list-style-type: none; }
        .announcement-item { background: #e9ecef; margin-bottom: 8px; padding: 10px; border-left: 4px solid #0056b3; border-radius: 3px; }
        .btn { display: inline-block; padding: 8px 12px; background: #6f42c1; color: white; text-decoration: none; border-radius: 4px; margin-top: 10px; }
    </style>
</head>
<body>
<div class="container">
    <div class="header">
        <h2>Welcome, <%= authenticatedUser.getUsername() %>!</h2>
        <span>Role: <strong><%= authenticatedUser.getRole() %></strong></span>
    </div>

    <% if ("CHURCH_LEADER".equalsIgnoreCase(authenticatedUser.getRole())) { %>
        <a href="notification.jsp" class="btn">Publish Announcement</a>
    <% } %>

    <h3>Live Church Announcements</h3>
    <div id="status" class="notification-box">Connecting to notification stream...</div>

    <ul id="notifications" class="announcement-list"></ul>
</div>

<script>
    const socket = new WebSocket("ws://" + window.location.host + "<%= request.getContextPath() %>/notifications");

    socket.onopen = function() {
        document.getElementById("status").innerText = "Status: Connected to Live Stream";
    };

    socket.onmessage = function(event) {
        const list = document.getElementById("notifications");
        const item = document.createElement("li");
        item.className = "announcement-item";
        item.innerText = event.data;
        list.insertBefore(item, list.firstChild);
    };

    socket.onclose = function() {
        document.getElementById("status").innerText = "Status: Disconnected from Live Stream";
        document.getElementById("status").style.backgroundColor = "#f8d7da";
    };
</script>
</body>
</html>