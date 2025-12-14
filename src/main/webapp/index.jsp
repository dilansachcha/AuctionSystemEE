<%@ page import="java.util.*, java.text.SimpleDateFormat, lk.fortyfourss.auction.model.Product" %>
<html>
<head>
    <title>Auctions</title>
    <style>
        .card-container { display: flex; flex-wrap: wrap; gap: 20px; padding: 20px; }
        .card {
            width: 300px; background: white; border: 1px solid #ccc; border-radius: 8px;
            overflow: hidden; box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }
        .card img { width: 100%; height: 200px; object-fit: cover; }
        .card-body { padding: 15px; }
        .card-title { font-size: 20px; font-weight: bold; }
        .card-price { margin: 10px 0; }
        .countdown { font-size: 14px; color: red; margin-bottom: 10px; }
        .btn { background: #007BFF; color: white; padding: 8px 12px; border: none; cursor: pointer; border-radius: 4px; }
        .btn:disabled { background: gray; }
    </style>
</head>
<body>
<h1 style="text-align:center;">Auctions</h1>
<div style="text-align:center; margin-top: 10px;">
    <a href="<%= request.getContextPath() %>/admin_login.jsp">
    <button class="btn" style="background-color: #28a745;">Admin Login</button>
    </a>
</div>

<%
    SimpleDateFormat displayFormat = new SimpleDateFormat("dd MMM yyyy, hh:mm a");
    SimpleDateFormat jsFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
%>

<div class="card-container">
    <%
        List<Product> products = (List<Product>) request.getAttribute("products");
        if (products != null) {
            for (Product p : products) {
                boolean isExpired = !"Available".equalsIgnoreCase(p.getStatus()) || p.getBidEndTime().before(new Date());
    %>
    <div class="card" style="background-color: <%= isExpired ? "#e0e0e0" : "white" %>;">
    <img
            src="<%= request.getContextPath() %>/images/<%= p.getImageUrl() != null ? p.getImageUrl() : "default.jpg" %>"
    <%--                src="<%= request.getContextPath() %>/images/<%=--%>
<%--                    p.getId() == 1 ? "laptop.jpg" :--%>
<%--                    p.getId() == 2 ? "iphone.jpg" :--%>
<%--                    p.getId() == 3 ? "chair.jpg" :--%>
<%--                    p.getId() == 4 ? "bat.jpg" :--%>
<%--                    p.getId() == 5 ? "elephant.jpg" :--%>
<%--                    "default.jpg"--%>
<%--                %>"--%>
                alt="<%= p.getName() %>">
        <div class="card-body">
            <div class="card-title"><%= p.getName() %></div>
            <div class="card-price">
                <%= p.isHasBid() ? "Current Bid" : "Starting Price" %>: Rs <%= p.getStartingPrice() %>
            </div>
            <%
                boolean isExpiringSoon = p.getStatus().equalsIgnoreCase("Available")
                        && p.getBidEndTime().after(new Date())
                        && (p.getBidEndTime().getTime() - System.currentTimeMillis()) < 120000; // 2 mins
            %>
            <div class="countdown">
                Ends at: <%= displayFormat.format(p.getBidEndTime()) %><br>
                <% if (isExpiringSoon) { %>
                <small style="color: gray;">(This page will refresh when auction ends)</small>
                <% } %>
            </div>

            <% if (isExpiringSoon) { %>
            <script>
                (function() {
                    const endTime = new Date("<%= jsFormat.format(p.getBidEndTime()) %>").getTime();
                    const now = new Date().getTime();
                    const timeRemaining = endTime - now;

                    if (timeRemaining > 0) {
                        setTimeout(() => {
                            location.reload();
                        }, timeRemaining + 1000);
                    }
                })();
            </script>
            <% } %>


        <%--            <button class="btn" onclick="showBidPopup(<%= p.getId() %>, <%= p.getStartingPrice() %>)">Bid Now</button>--%>

            <% if (isExpired) { %>
            <button class="btn" disabled style="background-color: gray;">Bidding Time Expired!</button>
            <% } else { %>
            <button class="btn" onclick="showBidPopup(<%= p.getId() %>, <%= p.getStartingPrice() %>)">Bid Now</button>
            <% } %>


        </div>
    </div>
    <%
            }
        }
    %>
</div>

<script>
    function showBidPopup(id, price) {
        const amount = prompt("Enter your bid amount (must be > " + price + ")");
        const email = prompt("Enter your email:");
        if (amount && email) {
            const form = document.createElement("form");
            form.method = "POST";
            form.action = "submit-bid";

            const fields = [
                { name: "productId", value: id },
                { name: "email", value: email },
                { name: "amount", value: amount }
            ];

            fields.forEach(field => {
                const input = document.createElement("input");
                input.type = "hidden";
                input.name = field.name;
                input.value = field.value;
                form.appendChild(input);
            });

            document.body.appendChild(form);
            form.submit();

        }
    }
</script>
</body>
</html>
