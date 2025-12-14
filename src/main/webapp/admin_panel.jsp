<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Admin Dashboard</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 20px;
        }

        h2 {
            text-align: center;
            color: #2c3e50;
        }

        .navbar {
            background-color: #333;
            padding: 10px;
            margin-bottom: 20px;
            text-align: center;
        }

        .navbar a {
            color: white;
            text-decoration: none;
            margin: 0 15px;
            font-weight: bold;
        }

        .card {
            border: 1px solid #ccc;
            border-left: 5px solid #2c3e50;
            padding: 15px;
            margin-bottom: 15px;
            background-color: #f9f9f9;
        }

        .card strong {
            color: #2980b9;
        }
    </style>

    <script>
        let safeNavigation = false;

        window.addEventListener("DOMContentLoaded", () => {
            document.querySelectorAll(".navbar a").forEach(link => {
                link.addEventListener("click", () => {
                    safeNavigation = true;
                });
            });
        });

        window.addEventListener("beforeunload", function (e) {
            if (!safeNavigation) {
                const msg = "Are you sure you want to leave the Admin Panel? You will be logged out.";
                e.preventDefault();
                e.returnValue = msg;
                return msg;
            }
        });
    </script>

</head>
<body>

<div class="navbar">
    <a href="AdminPanelServlet">📨 Bid Notifications</a>
    <a href="AllAuctionsServlet">📦 All Auctions</a>
    <a href="BidHistoryServlet">📈 Bid History</a>
    <a href="javascript:void(0);">👤 User Activity</a>
    <a href="#" onclick="confirmLogout(event)">🚪 Logout</a>

</div>

<h2>📨 Bid Notifications</h2>

<%
    List<String> messages = (List<String>) request.getAttribute("messages");
    if (messages != null && !messages.isEmpty()) {
        for (String msg : messages) {
%>
<div class="card">
    <strong><%= msg %></strong>
</div>
<%
    }
} else {
%>
<p>No bid messages yet.</p>
<%
    }
%>

<script>
    function confirmLogout(e) {
        e.preventDefault();
        safeNavigation = true;
        if (confirm("Are you sure you want to logout?")) {
            window.location.href = 'LogoutServlet';
        }
    }

    window.addEventListener("popstate", function (event) {
        const shouldLogout = confirm("Going back will log you out. Continue?");
        if (shouldLogout) {
            window.location.href = 'LogoutServlet';
        } else {
            history.pushState(null, null, window.location.href);
        }
    });

    history.pushState(null, null, window.location.href);
</script>


</body>
</html>
