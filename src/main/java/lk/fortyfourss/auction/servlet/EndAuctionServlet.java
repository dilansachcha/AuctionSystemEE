package lk.fortyfourss.auction.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.fortyfourss.auction.service.ProductService;

import java.io.IOException;

@WebServlet("/EndAuctionServlet")
public class EndAuctionServlet extends HttpServlet {

    @EJB
    private ProductService productService;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long productId = Long.parseLong(request.getParameter("productId"));
        productService.markAsExpired(productId);
        response.sendRedirect("AllAuctionsServlet");
    }
}
