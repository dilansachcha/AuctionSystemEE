<%@ page import="java.util.*, java.sql.Timestamp" %>
<html>
<head>
  <title>Bid History</title>
  <style>
    body { font-family: Arial; padding: 20px; }
    table { width: 100%; border-collapse: collapse; margin-top: 20px; }
    th, td { border: 1px solid #ccc; padding: 10px; text-align: center; }
    button { width: 100%; margin-top: 20px; padding: 6px; font-family: Arial; font-style: oblique; font-weight: bold; border: 3px solid; background-color: #FFFFED;}

    .high-bid {
      background-color: #d4edda;
      color: #155724;
      font-weight: bold;
    }
  </style>
</head>
<body>

<h2>Bid History</h2>

<%
  List<Object[]> history = (List<Object[]>) request.getAttribute("history");

  // Step 1: Determine max bid per product
  Map<String, Double> maxBids = new HashMap<>();
  for (Object[] row : history) {
    double amount = (Double) row[0];
    String product = (String) row[3];

    maxBids.put(product, Math.max(maxBids.getOrDefault(product, 0.0), amount));
  }
%>

<table id="bidTable">
  <tr>
    <th>User Email</th>
    <th>Product Name</th>
    <th>Amount</th>
    <th>Time</th>
  </tr>

  <%
    for (Object[] row : history) {
      double amount = (Double) row[0];
      Timestamp time = (Timestamp) row[1];
      String email = (String) row[2];
      String product = (String) row[3];

      boolean isHighest = amount == maxBids.get(product);
  %>
  <tr class="<%= isHighest ? "high-bid" : "" %>">
    <td><%= email %></td>
    <td><%= product %></td>
    <td>Rs <%= amount %></td>
    <td><%= new java.text.SimpleDateFormat("dd MMM yyyy, hh:mm a").format(time) %></td>
  </tr>
  <%
    }
  %>
</table>

<button onclick="exportToCSV()">Download CSV</button>

<script>
  function exportToCSV() {
    const table = document.getElementById("bidTable");
    let rows = [];

    for (let row of table.rows) {
      let cells = [];
      for (let cell of row.cells) {
        let text = cell.textContent.trim().replace(/"/g, '""');
        cells.push(`"${text}"`);
      }
      rows.push(cells.join(","));
    }

    const csvContent = '\uFEFF' + rows.join("\n");  // \uFEFF = UTF-8 BOM
    const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' });

    const link = document.createElement("a");
    link.href = URL.createObjectURL(blob);
    link.setAttribute("download", "bid_history.csv");
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
  }
</script>


</body>
</html>
