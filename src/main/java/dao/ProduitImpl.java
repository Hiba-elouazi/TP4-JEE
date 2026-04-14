package dao;

import java.util.ArrayList;
import java.util.List;
 
public class ProduitImpl implements ProduitDAO {

    private List<Produit> produits   = new ArrayList<>();
    private long          compteurId = 0;
 
    public void init() {
        addProduit(new Produit("PC Portable Dell",    "Dell Inspiron i7, 16Go RAM",  8500.0));
        addProduit(new Produit("PC Portable HP",      "HP Pavilion i5, 8Go RAM",     6200.0));
        addProduit(new Produit("Smartphone Samsung",  "Galaxy S21, 128Go",           5500.0));
        addProduit(new Produit("Tablette iPad",       "Apple iPad Pro 11 pouces",    9000.0));
        addProduit(new Produit("Ecran LG 4K",         "LG 27 pouces 4K IPS",         3200.0));
    }

    @Override
    public void addProduit(Produit p) {
        compteurId++;
        p.setIdProduit(compteurId);
        produits.add(p);
    }

    @Override
    public void deleteProduit(Long id) {
        Produit p = getProduitById(id);
        if (p != null) produits.remove(p);
    }

    @Override
    public Produit getProduitById(Long id) {
        for (Produit p : produits)
            if (p.getIdProduit().equals(id)) return p;
        return null;
    }

    @Override
    public List<Produit> getAllProduits() {
        return produits;
    }

    @Override
    public void updateProduit(Produit p) {
        for (Produit existant : produits) {
            if (existant.getIdProduit().equals(p.getIdProduit())) {
                existant.setNom(p.getNom());
                existant.setDescription(p.getDescription());
                existant.setPrix(p.getPrix());
                break;
            }
        }
    }
}