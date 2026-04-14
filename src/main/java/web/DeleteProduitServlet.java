package web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import services.ProduitMetier;
import services.ProduitMetierImpl;

public class DeleteProduitServlet extends HttpServlet {

    private static final ProduitMetier metier = ProduitMetierImpl.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            Long id = Long.parseLong(req.getParameter("id"));
            if (metier.getProduitById(id) == null) {
                resp.sendRedirect(req.getContextPath() + "/listProduits?messageErreur=Produit+introuvable");
                return;
            }
            metier.deleteProduit(id);
            resp.sendRedirect(req.getContextPath() + "/listProduits?messageSucces=Produit+supprime");
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/listProduits?messageErreur=ID+invalide");
        }
    }
}