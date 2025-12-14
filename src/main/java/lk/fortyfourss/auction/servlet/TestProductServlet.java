package lk.fortyfourss.auction.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import lk.fortyfourss.auction.model.Product;
import lk.fortyfourss.auction.service.ProductService;

@WebServlet("/test-products")
public class TestProductServlet extends HttpServlet {

    @EJB
    private ProductService productService;

//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
//            throws ServletException, IOException {
//        List<Product> products = productService.getAllProducts();
//        PrintWriter out = resp.getWriter();
//        resp.setContentType("text/html");
//        out.println("<h2>All Products</h2>");
//        for (Product product : products) {
//            out.println("<p>ID: " + product.getId()
//                    + ", Name: " + product.getName()
//                    + ", Price: " + product.getStartingPrice()
//                    + ", Status: " + product.getStatus() + "</p>");
//        }
//    }
}
