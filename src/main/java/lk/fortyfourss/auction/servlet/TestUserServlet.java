package lk.fortyfourss.auction.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import lk.fortyfourss.auction.model.User;
import lk.fortyfourss.auction.service.UserService;

@WebServlet("/test-users")
public class TestUserServlet extends HttpServlet {

    @EJB
    private UserService userService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<User> users = userService.getAllUsers();
        PrintWriter out = resp.getWriter();
        resp.setContentType("text/html");
        out.println("<h2>All Users</h2>");
        for (User user : users) {
            out.println("<p>ID: " + user.getId() + ", Name: " + user.getName() + ", Email: " + user.getEmail() + "</p>");
        }
    }
}
