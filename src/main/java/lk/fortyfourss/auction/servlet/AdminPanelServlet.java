package lk.fortyfourss.auction.servlet;

import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.fortyfourss.auction.singleton.BidMessageCollectorBean;

import java.io.IOException;
import java.util.List;

@WebServlet("/AdminPanelServlet")
public class AdminPanelServlet extends HttpServlet {

    @Inject
    private BidMessageCollectorBean collector;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        if (session.getAttribute("adminEmail") == null) {
            response.sendRedirect("admin_login.jsp");
            return;
        }

        List<String> messages = collector.getMessages();
        request.setAttribute("messages", messages);
        request.getRequestDispatcher("admin_panel.jsp").forward(request, response);
    }
}
