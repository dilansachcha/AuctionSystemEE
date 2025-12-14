package lk.fortyfourss.auction.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.fortyfourss.auction.model.Product;
import lk.fortyfourss.auction.service.ProductService;

import java.io.IOException;
import java.util.List;

@WebServlet("/AllAuctionsServlet")
public class AllAuctionsServlet extends HttpServlet {

    @EJB
    private ProductService productService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("adminEmail") == null) {
            response.sendRedirect("admin_login.jsp");
            return;
        }

        List<Product> allProducts = productService.getAllProducts();
        request.setAttribute("products", allProducts);
        request.getRequestDispatcher("all_auctions.jsp").forward(request, response);
    }
}
