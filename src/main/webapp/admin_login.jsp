<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Admin Login</title></head>
<body>
<h2>Admin Login</h2>
<form method="post" action="AdminLoginServlet">
    <label>Email:</label>
    <input type="email" name="email" required>
    <button type="submit">Login</button>
</form>

<%
    String error = (String) request.getAttribute("error");
    if (error != null) {
%>
<p style="color:red;"><%= error %></p>
<% } %>

<%
    if (session != null && session.getAttribute("adminEmail") != null) {
        response.sendRedirect("AdminPanelServlet");
        return;
    }
%>

</body>
</html>
