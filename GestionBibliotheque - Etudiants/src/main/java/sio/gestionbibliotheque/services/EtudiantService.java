package sio.gestionbibliotheque.services;

import org.springframework.stereotype.Service;
import sio.gestionbibliotheque.entities.Etudiant;
import sio.gestionbibliotheque.repositories.EtudiantRepository;

import java.util.List;

@Service
public class EtudiantService
{
    private final EtudiantRepository etudiantRepository;

    public EtudiantService(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }

    public List<Etudiant> trouverTous() {
        return etudiantRepository.findAllByOrderByIdAsc();
    }
}
