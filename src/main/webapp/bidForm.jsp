<!-- bidForm.jsp -->
<% response.sendRedirect("index.jsp"); %>

<%--<%@ page import="lk.fortyfourss.auction.model.Product" %>--%>
<%--<%@ page import="jakarta.naming.*, jakarta.ejb.*, lk.fortyfourss.auction.service.*" %>--%>
<%--<%@ page import="jakarta.naming.InitialContext, java.util.*, java.sql.*" %>--%>

<%--<%--%>
<%--    long productId = Long.parseLong(request.getParameter("productId"));--%>
<%--    String email = request.getParameter("email");--%>
<%--    double enteredAmount = Double.parseDouble(request.getParameter("amount"));--%>

<%--    InitialContext ctx = new InitialContext();--%>
<%--    ProductService productService = (ProductService) ctx.lookup("java:global/auction-sys-1.0-SNAPSHOT/ProductService");--%>
<%--    UserService userService = (UserService) ctx.lookup("java:global/auction-sys-1.0-SNAPSHOT/UserService");--%>
<%--    BidManagerBean bidManager = (BidManagerBean) ctx.lookup("java:global/auction-sys-1.0-SNAPSHOT/BidManagerBean");--%>

<%--    Product product = productService.getProductById(productId);--%>
<%--    long userId = userService.getUserIdByEmail(email);--%>

<%--    double highestBid = bidManager.getHighestBid(productId);--%>
<%--    double minRequired = highestBid > 0 ? highestBid : product.getStartingPrice();--%>

<%--    if (enteredAmount <= minRequired) {--%>
<%--%>--%>
<%--<p style="color:red;">Bid must be higher than Rs <%= minRequired %>. Please go back and try again.</p>--%>
<%--<%--%>
<%--} else {--%>
<%--    bidManager.placeBid(productId, userId, enteredAmount);--%>
<%--%>--%>
<%--<p style="color:green;">Your bid of Rs <%= enteredAmount %> has been placed successfully!</p>--%>
<%--<a href="index.jsp">Back to Auctions</a>--%>
<%--<%--%>
<%--    }--%>
<%--%>--%>
