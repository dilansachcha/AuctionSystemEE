package lk.fortyfourss.auction.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;
import lk.fortyfourss.auction.model.Product;

@WebServlet(name = "HomeServlet", value = "/")
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Product> products = new ArrayList<>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/auctionsys?useSSL=false&allowPublicKeyRetrieval=true",
                    "root",
                    "aqimcmp5"
            );

            String sql = "SELECT * FROM products";
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Product p = new Product();
                long productId = rs.getLong("id");

                p.setId(productId);
                p.setName(rs.getString("name"));
                p.setStartingPrice(rs.getDouble("starting_price"));
                p.setImageUrl(rs.getString("image_url"));
                p.setBidEndTime(rs.getTimestamp("bid_end_time"));
                p.setStatus(rs.getString("status"));

                String bidSql = "SELECT MAX(amount) AS highest_bid FROM bids WHERE product_id = ?";//highest for prod
                PreparedStatement bidStmt = con.prepareStatement(bidSql);
                bidStmt.setLong(1, productId);
                ResultSet bidRs = bidStmt.executeQuery();

                double highestBid = 0;
                if (bidRs.next()) {
                    highestBid = bidRs.getDouble("highest_bid");
                }
                bidRs.close();
                bidStmt.close();

                if (highestBid > 0) {
                    p.setStartingPrice(highestBid);
                    p.setHasBid(true);
                } else {
                    p.setHasBid(false);
                }

                products.add(p);
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("products", products);
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}
