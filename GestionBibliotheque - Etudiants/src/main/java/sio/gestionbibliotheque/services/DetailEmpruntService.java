package sio.gestionbibliotheque.services;

import org.springframework.stereotype.Service;
import sio.gestionbibliotheque.entities.DetailEmprunt;
import sio.gestionbibliotheque.repositories.DetailEmpruntRepository;

import java.util.List;

@Service
public class DetailEmpruntService
{
    private final DetailEmpruntRepository detailEmpruntRepository;

    public DetailEmpruntService(DetailEmpruntRepository detailEmpruntRepository) {
        this.detailEmpruntRepository = detailEmpruntRepository;
    }

    public List<DetailEmprunt> trouverHistorique() {
        return detailEmpruntRepository.trouverHistorique();
    }
}
