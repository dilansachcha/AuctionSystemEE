package lk.fortyfourss.auction.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.fortyfourss.auction.service.UserService;
import lk.fortyfourss.auction.model.User;

import java.io.IOException;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {

    @EJB
    private UserService userService;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");

        User user = userService.getUserByEmail(email);
        if (user != null && "admin".equalsIgnoreCase(user.getRole())) {
            request.getSession().setAttribute("adminEmail", email);
            response.sendRedirect("AdminPanelServlet");
        } else {
            request.setAttribute("error", "Invalid admin email.");
            request.getRequestDispatcher("admin_login.jsp").forward(request, response);
        }
    }
}

