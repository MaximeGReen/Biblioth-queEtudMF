package sio.gestionbibliotheque.services;

import org.springframework.stereotype.Service;
import sio.gestionbibliotheque.entities.Auteur;
import sio.gestionbibliotheque.entities.Categorie;
import sio.gestionbibliotheque.entities.Livre;
import sio.gestionbibliotheque.repositories.LivreRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class LivreService
{
    private final LivreRepository livreRepository;

    public LivreService(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }

    public List<Livre> trouverTous() {
        return livreRepository.trouverTousAvecAuteurEtCategorie();
    }

    public List<Livre> trouverDisponibles() {
        return livreRepository.trouverDisponibles(LocalDate.now());
    }

    public void ajouterLivre(String titre, int annee, Auteur auteur, Categorie categorie) {
        Livre livre = new Livre();
        livre.setTitre(titre);
        livre.setAnnee(annee);
        livre.setUnAuteur(auteur);
        livre.setUneCategorie(categorie);
        livreRepository.save(livre);
    }

    public long compterLivres() {
        return livreRepository.count();
    }
}
