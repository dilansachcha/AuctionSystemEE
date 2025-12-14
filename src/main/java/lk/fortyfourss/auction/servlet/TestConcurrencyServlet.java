package lk.fortyfourss.auction.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.fortyfourss.auction.ejb.BidManagerBean;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/test-concurrency")
public class TestConcurrencyServlet extends HttpServlet {

    @EJB
    private BidManagerBean bidManager;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Long productId = 3L;
        List<Thread> threads = new ArrayList<>();
        long startTime = System.nanoTime();

        for (int i = 0; i < 10; i++) {
            Long userId = (long) ((i % 4) + 1);
            double bidAmount = 5000 + (i * 100);

            Runnable task = () -> {
                synchronized (BidManagerBean.class) {
                    lk.fortyfourss.auction.model.Product product = bidManager.getProductById(productId);

                    if (product == null) {
                        System.out.println("Product not found.");
                        return;
                    }

                    boolean isAvailable = "Available".equalsIgnoreCase(product.getStatus());
                    boolean notExpired = product.getBidEndTime().after(new java.util.Date());

                    if (!isAvailable || !notExpired) {
                        System.out.println("Bidding not allowed: Product " + productId + " is not available or bidding time has expired.");
                        return;
                    }

                    double currentHighest = bidManager.getHighestBid(productId);
                    if (bidAmount > currentHighest) {
                        bidManager.placeBid(productId, userId, bidAmount);
                        System.out.println("Bid accepted: Rs " + bidAmount + " by user " + userId + " on product " + productId);
                    } else {
                        System.out.println("Bid rejected: Rs " + bidAmount + " by user " + userId + " on product " + productId);
                    }
                }
            };

            threads.add(new Thread(task));
        }

        threads.forEach(Thread::start);
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        long endTime = System.nanoTime();
        long duration = (endTime - startTime) / 1_000_000;
        response.getWriter().println("10 concurrent bids tested in " + duration + " ms");
    }
}
