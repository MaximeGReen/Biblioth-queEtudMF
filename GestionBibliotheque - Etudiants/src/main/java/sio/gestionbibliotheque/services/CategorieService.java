package sio.gestionbibliotheque.services;

import org.springframework.stereotype.Service;
import sio.gestionbibliotheque.entities.Categorie;
import sio.gestionbibliotheque.repositories.CategorieRepository;

import java.util.List;

@Service
public class CategorieService
{
    private final CategorieRepository categorieRepository;

    public CategorieService(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    public List<Categorie> trouverTous() {
        return categorieRepository.findAll();
    }
}
