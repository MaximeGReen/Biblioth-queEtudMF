package sio.gestionbibliotheque.services;

import org.springframework.stereotype.Service;
import sio.gestionbibliotheque.entities.Auteur;
import sio.gestionbibliotheque.repositories.AuteurRepository;

import java.util.List;

@Service
public class AuteurService
{
    private final AuteurRepository auteurRepository;

    public AuteurService(AuteurRepository auteurRepository) {
        this.auteurRepository = auteurRepository;
    }

    public List<Auteur> trouverTous() {
        return auteurRepository.findAll();
    }
}
