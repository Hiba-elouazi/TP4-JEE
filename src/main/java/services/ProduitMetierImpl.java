package services;

import java.util.ArrayList;
import java.util.List;
import dao.Produit;
import dao.ProduitDAO;
import dao.ProduitImpl;
 
public class ProduitMetierImpl implements ProduitMetier {

    private static ProduitMetierImpl instance;
    private ProduitDAO dao;

    private ProduitMetierImpl() {
        dao = new ProduitImpl();
        ((ProduitImpl) dao).init();
    }

    public static synchronized ProduitMetierImpl getInstance() {
        if (instance == null) instance = new ProduitMetierImpl();
        return instance;
    }

    @Override
    public void addProduit(Produit p) {
        if (p.getNom() == null || p.getNom().trim().isEmpty())
            throw new IllegalArgumentException("Le nom ne peut pas etre vide.");
        if (p.getPrix() == null || p.getPrix() < 0)
            throw new IllegalArgumentException("Le prix doit etre positif.");
        dao.addProduit(p);
    }

    @Override
    public void deleteProduit(Long id) { dao.deleteProduit(id); }

    @Override
    public List<Produit> getAllProduits() { return dao.getAllProduits(); }

    @Override
    public Produit getProduitById(Long id) { return dao.getProduitById(id); }

    @Override
    public void updateProduit(Produit p) {
        if (p.getNom() == null || p.getNom().trim().isEmpty())
            throw new IllegalArgumentException("Le nom ne peut pas etre vide.");
        if (p.getPrix() == null || p.getPrix() < 0)
            throw new IllegalArgumentException("Le prix doit etre positif.");
        dao.updateProduit(p);
    }

    @Override
    public List<Produit> rechercherParMotCle(String motCle) {
        if (motCle == null || motCle.trim().isEmpty()) return dao.getAllProduits();
        List<Produit> resultats = new ArrayList<>();
        String mc = motCle.toLowerCase().trim();
        for (Produit p : dao.getAllProduits())
            if (p.getNom().toLowerCase().contains(mc) || p.getDescription().toLowerCase().contains(mc))
                resultats.add(p);
        return resultats;
    }
}