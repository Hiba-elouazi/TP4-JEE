package web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import dao.Produit;
import services.ProduitMetier;
import services.ProduitMetierImpl;

public class UpdateProduitServlet extends HttpServlet {

    private static final ProduitMetier metier = ProduitMetierImpl.getInstance();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        try {
            Long   id   = Long.parseLong(req.getParameter("idProduit").trim());
            Double prix = Double.parseDouble(req.getParameter("prix").trim());
            String nom  = req.getParameter("nom");
            String desc = req.getParameter("description");

            Produit p = new Produit();
            p.setIdProduit(id);
            p.setNom(nom.trim());
            p.setDescription(desc.trim());
            p.setPrix(prix);
            metier.updateProduit(p);

            resp.sendRedirect(req.getContextPath() + "/listProduits?messageSucces=Produit+mis+a+jour");

        } catch (NumberFormatException e) {
            req.setAttribute("messageErreur", "Donnees invalides : verifiez l'ID et le prix.");
            req.setAttribute("listeProduits", metier.getAllProduits());
            req.getRequestDispatcher("/views/index.jsp").forward(req, resp);
        } catch (IllegalArgumentException e) {
            req.setAttribute("messageErreur", e.getMessage());
            req.setAttribute("listeProduits", metier.getAllProduits());
            req.getRequestDispatcher("/views/index.jsp").forward(req, resp);
        }
    }
}