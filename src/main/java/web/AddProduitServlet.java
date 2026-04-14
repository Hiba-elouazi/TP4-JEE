package web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import dao.Produit;
import services.ProduitMetier;
import services.ProduitMetierImpl;

public class AddProduitServlet extends HttpServlet {

    private static final ProduitMetier metier = ProduitMetierImpl.getInstance();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String nom         = req.getParameter("nom");
        String description = req.getParameter("description");
        String prixStr     = req.getParameter("prix");

        try {
            Double prix = Double.parseDouble(prixStr.trim());
            metier.addProduit(new Produit(nom.trim(), description.trim(), prix));
            resp.sendRedirect(req.getContextPath() + "/listProduits?messageSucces=Produit+ajoute+avec+succes");

        } catch (NumberFormatException e) {
            req.setAttribute("messageErreur", "Le prix doit etre un nombre valide.");
            req.setAttribute("listeProduits", metier.getAllProduits());
            req.getRequestDispatcher("/views/index.jsp").forward(req, resp);
        } catch (IllegalArgumentException e) {
            req.setAttribute("messageErreur", e.getMessage());
            req.setAttribute("listeProduits", metier.getAllProduits());
            req.getRequestDispatcher("/views/index.jsp").forward(req, resp);
        }
    }
}