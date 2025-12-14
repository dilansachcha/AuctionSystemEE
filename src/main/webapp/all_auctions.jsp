<%@ page import="java.util.*, lk.fortyfourss.auction.model.Product" %>

<%
    java.text.SimpleDateFormat displayFormat = new java.text.SimpleDateFormat("dd MMM yyyy, hh:mm a");
%>

<html>
<head>
    <title>All Auctions</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ccc; padding: 10px; text-align: center; }
        .btn { padding: 6px 12px; background-color: #e74c3c; color: white; border: none; cursor: pointer; }
        .btn:disabled { background-color: gray; }
    </style>
</head>
<body>

<h2>All Auctions</h2>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Status</th>
        <th>Ends At</th>
        <th>Action</th>
    </tr>
    <%
        List<Product> products = (List<Product>) request.getAttribute("products");
        if (products != null) {
            for (Product p : products) {
    %>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getName() %></td>
        <td><%= p.getStatus() %></td>
        <td><%= displayFormat.format(p.getBidEndTime()) %></td>
        <td>
            <% if ("Available".equalsIgnoreCase(p.getStatus())) { %>
            <form action="EndAuctionServlet" method="post" style="margin:0;">
                <input type="hidden" name="productId" value="<%= p.getId() %>">
                <button class="btn">End Auction</button>
            </form>
            <% } else { %>
            <button class="btn" disabled>Already Expired</button>
            <% } %>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

</body>
</html>
