package filters;

import dao.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
 
public class RoleFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest  req  = (HttpServletRequest)  request;
        HttpServletResponse resp = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("userConnecte") : null;

        if (user != null && "ADMIN".equals(user.getRole())) {
            chain.doFilter(request, response);
        } else {
            req.setAttribute("messageErreur",
                "Acces refuse : role ADMIN requis pour cette action.");
            req.setAttribute("listeProduits",
                services.ProduitMetierImpl.getInstance().getAllProduits());
            req.getRequestDispatcher("/views/error.jsp").forward(req, resp);
        }
    }

    @Override public void init(FilterConfig fc) {}
    @Override public void destroy() {}
}