package web;

import dao.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;


public class LoginServlet extends HttpServlet {

    private static final List<User> USERS = new ArrayList<>();

    static {
        USERS.add(new User("admin",    "admin123", "ADMIN"));
        USERS.add(new User("user",     "user123",  "USER"));
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        if ("true".equals(req.getParameter("logout"))) {
            HttpSession session = req.getSession(false);
            if (session != null) session.invalidate();
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("userConnecte") != null) {
            resp.sendRedirect(req.getContextPath() + "/listProduits");
            return;
        }

        req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (username == null || username.trim().isEmpty()
         || password == null || password.trim().isEmpty()) {
            req.setAttribute("erreur", "Veuillez remplir tous les champs.");
            req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
            return;
        }

        User found = null;
        for (User u : USERS)
            if (u.getUsername().equals(username.trim()) && u.getPassword().equals(password.trim())) {
                found = u; break;
            }

        if (found != null) {
            HttpSession session = req.getSession(true);
            session.setAttribute("userConnecte", found);
            session.setAttribute("role", found.getRole());
            session.setMaxInactiveInterval(30 * 60);
            resp.sendRedirect(req.getContextPath() + "/listProduits");
        } else {
            req.setAttribute("erreur", "Nom d'utilisateur ou mot de passe incorrect.");
            req.setAttribute("username", username);
            req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
        }
    }
}