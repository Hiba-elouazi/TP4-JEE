package web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import dao.Produit;
import services.ProduitMetier;
import services.ProduitMetierImpl;

public class EditProduitServlet extends HttpServlet {

    private static final ProduitMetier metier = ProduitMetierImpl.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            Long id = Long.parseLong(req.getParameter("id"));
            Produit produit = metier.getProduitById(id);

            if (produit == null) {
                req.setAttribute("messageErreur", "Produit introuvable avec l'ID : " + id);
                req.setAttribute("listeProduits", metier.getAllProduits());
                req.getRequestDispatcher("/views/index.jsp").forward(req, resp);
                return;
            }

            req.setAttribute("produitEdit",  produit);
            req.setAttribute("listeProduits", metier.getAllProduits());
            req.getRequestDispatcher("/views/index.jsp").forward(req, resp);

        } catch (NumberFormatException e) {
            req.setAttribute("messageErreur", "ID invalide.");
            req.setAttribute("listeProduits", metier.getAllProduits());
            req.getRequestDispatcher("/views/index.jsp").forward(req, resp);
        }
    }
}