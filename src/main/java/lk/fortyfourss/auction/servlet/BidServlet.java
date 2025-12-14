package lk.fortyfourss.auction.servlet;

import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.fortyfourss.auction.ejb.BidManagerBean;
import lk.fortyfourss.auction.service.ProductService;
import lk.fortyfourss.auction.service.UserService;
import lk.fortyfourss.auction.model.Product;
import lk.fortyfourss.auction.model.User;
import lk.fortyfourss.auction.model.Bid;
import lk.fortyfourss.auction.singleton.AuctionTrackerBean;

import java.io.IOException;
import java.sql.Timestamp;

@WebServlet("/submit-bid")
public class BidServlet extends HttpServlet {

    @Inject
    private AuctionTrackerBean tracker;

    @EJB
    private BidManagerBean bidManager;

    @EJB
    private ProductService productService;

    @EJB
    private UserService userService;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Long productId = Long.parseLong(request.getParameter("productId"));
        String email = request.getParameter("email");
        double enteredAmount = Double.parseDouble(request.getParameter("amount"));

        Product product = productService.getProductById(productId);
        Long userId = userService.getUserIdByEmail(email);

        if (!"Available".equalsIgnoreCase(product.getStatus()) ||
                product.getBidEndTime().before(new java.util.Date())) {

            request.setAttribute("message", "❌ Bidding closed. Auction has expired.");
            request.setAttribute("itemId", productId);
            request.getRequestDispatcher("result.jsp").forward(request, response);
            return;
        }

        double dbHighest = bidManager.getHighestBid(productId);
        double minRequired = Math.max(dbHighest, product.getStartingPrice());

        if (enteredAmount <= minRequired) {
            request.setAttribute("message", "❌ Failed to Submit! Your Bid must be higher than the Current Highest Bid of Rs " + minRequired);
        } else {
            bidManager.placeBid(productId, userId, enteredAmount);

            Bid newBid = new Bid();
            newBid.setProductId(productId);
            newBid.setUserId(userId);
            newBid.setAmount(enteredAmount);
            newBid.setTimestamp(new Timestamp(System.currentTimeMillis()));

            tracker.recordBid(newBid); //live session tracking

            request.setAttribute("message", "✅ Bid placed successfully!");
        }

        request.setAttribute("itemId", productId);
        request.setAttribute("highestBid", bidManager.getHighestBid(productId));

        Product productDetails = productService.getProductById(productId);
        User userDetails = userService.getUserById(userId);

        request.setAttribute("productName", productDetails.getName());
        request.setAttribute("userEmail", userDetails.getEmail());

        request.getRequestDispatcher("result.jsp").forward(request, response);
    }
}
