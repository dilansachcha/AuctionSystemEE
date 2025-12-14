package lk.fortyfourss.auction.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.fortyfourss.auction.ejb.BidManagerBean;

import java.io.IOException;
import java.util.List;

@WebServlet("/BidHistoryServlet")
public class BidHistoryServlet extends HttpServlet {

    @EJB
    private BidManagerBean bidManager;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Object[]> history = bidManager.getBidHistoryWithDetails();  //EJB
        request.setAttribute("history", history);  // JSP
        request.getRequestDispatcher("bid_history.jsp").forward(request, response);  //view
    }
}
