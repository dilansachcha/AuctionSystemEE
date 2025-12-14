<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Bid Submission Result</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background: #f5f5f5;
      margin: 0;
      padding: 0;
    }
    .container {
      display: flex;
      height: 100vh;
      align-items: center;
      justify-content: center;
    }
    .card {
      background: white;
      padding: 30px 40px;
      border-radius: 10px;
      box-shadow: 0 4px 8px rgba(0,0,0,0.1);
      text-align: center;
      max-width: 500px;
    }
    h2 {
      color: #007BFF;
      margin-bottom: 20px;
    }
    .message {
      font-size: 16px;
      margin-bottom: 20px;
    }
    .highlight {
      color: #28a745;
      font-weight: bold;
    }
    .info {
      font-size: 16px;
      color: #333;
      margin: 8px 0;
    }
    .label {
      font-weight: bold;
      color: #555;
    }
    .btn {
      margin-top: 25px;
      padding: 10px 20px;
      background: #28a745;
      color: white;
      text-decoration: none;
      border-radius: 5px;
      display: inline-block;
    }
    .btn:hover {
      background: #218838;
    }
  </style>
</head>
<body>
<div class="container">
  <div class="card">
    <h2>Bid Submission Result</h2>

    <p class="message"><span class="label">Message:</span> <span class="highlight">${message}</span></p>

    <p class="info"><span class="label">Item:</span> ${productName} (ID: ${itemId})</p>
    <p class="info"><span class="label">Highest-Bidded User:</span> ${userEmail}</p>
    <p class="info"><span class="label">Current Highest Bid:</span> Rs ${highestBid}</p>

    <a class="btn" href="./">Back to Auctions</a>
  </div>
</div>
</body>
</html>
