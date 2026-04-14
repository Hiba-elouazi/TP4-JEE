package web;

import java.io.IOException;
import java.util.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import dao.Produit;
import services.ProduitMetier;
import services.ProduitMetierImpl;


public class ListProduitServlet extends HttpServlet {

    private static final ProduitMetier metier = ProduitMetierImpl.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam     = req.getParameter("idProduit");
        String motCleParam = req.getParameter("motCle");
        List<Produit> liste;

        try {
            if (idParam != null && !idParam.trim().isEmpty()) {
                Long id = Long.parseLong(idParam.trim());
                Produit p = metier.getProduitById(id);
                liste = new ArrayList<>();
                if (p != null) liste.add(p);
                else req.setAttribute("messageInfo", "Aucun produit trouve avec l'ID : " + id);

            } else if (motCleParam != null && !motCleParam.trim().isEmpty()) {
                liste = metier.rechercherParMotCle(motCleParam.trim());
                if (liste.isEmpty())
                    req.setAttribute("messageInfo", "Aucun resultat pour : \"" + motCleParam + "\"");
                req.setAttribute("motCle", motCleParam);

            } else {
                liste = metier.getAllProduits();
            }
        } catch (NumberFormatException e) {
            liste = metier.getAllProduits();
            req.setAttribute("messageErreur", "Format d'ID invalide.");
        }

        req.setAttribute("listeProduits", liste);
        req.getRequestDispatcher("/views/index.jsp").forward(req, resp);
    }
}