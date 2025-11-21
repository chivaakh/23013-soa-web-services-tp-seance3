package com.supnum.soapbibliotheque.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.supnum.livre.Livre;

@Service
public class BibliothequeService {
    private final Map<String, Livre> livres = new HashMap<>();
    
    // Initialisation avec quelques données
    public BibliothequeService() {
        Livre livre1 = new Livre();
        livre1.setIsbn("978-3-16-148410-0");
        livre1.setTitre("Clean Code");
        livre1.setAuteur("Robert C. Martin");
        livre1.setAnneePublication(2008);
        livre1.setDisponible(true);
        livres.put(livre1.getIsbn(), livre1);
        
        Livre livre2 = new Livre();
        livre2.setIsbn("978-0-13-468599-1");
        livre2.setTitre("Design Patterns");
        livre2.setAuteur("Gang of Four");
        livre2.setAnneePublication(1994);
        livre2.setDisponible(true);
        livres.put(livre2.getIsbn(), livre2);
    }
    
    // Récupérer un livre par ISBN
    public Livre getLivreByIsbn(String isbn) {
        return livres.get(isbn);
    }
    
    // Récupérer tous les livres
    public List<Livre> getAllLivres() {
        return new ArrayList<>(livres.values());
    }
    
    // Ajouter un nouveau livre
    public Livre addLivre(Livre livre) {
        livres.put(livre.getIsbn(), livre);
        return livre;
    }
    
    // Supprimer un livre
    public boolean deleteLivre(String isbn) {
        return livres.remove(isbn) != null;
    }
    
    // Emprunter un livre
    public Livre emprunterLivre(String isbn) {
        Livre livre = livres.get(isbn);
        if (livre != null && livre.isDisponible()) {
            livre.setDisponible(false);
            return livre;
        }
        return null;
    }
    
    // Retourner un livre
    public Livre retournerLivre(String isbn) {
        Livre livre = livres.get(isbn);
        if (livre != null) {
            livre.setDisponible(true);
            return livre;
        }
        return null;
    }
}