<%@page import="com.jmteamconsulting.sgps.models.User"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Hello World!</h1>
        <p>Users list page.</p>
        
        <ul>
            <%
                List<User> users = (List<User>) request.getAttribute("users");

                for (User user: users) {
            %>
                <li><%= user.getIdNumber() %></li>
            <%
                }
            %>
        </ul>
    </body>
</html>
