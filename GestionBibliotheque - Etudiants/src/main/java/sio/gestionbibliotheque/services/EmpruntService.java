package sio.gestionbibliotheque.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sio.gestionbibliotheque.dto.StatistiqueEtudiant;
import sio.gestionbibliotheque.entities.DetailEmprunt;
import sio.gestionbibliotheque.entities.DetailEmpruntId;
import sio.gestionbibliotheque.entities.Emprunt;
import sio.gestionbibliotheque.entities.Etudiant;
import sio.gestionbibliotheque.entities.Livre;
import sio.gestionbibliotheque.repositories.DetailEmpruntRepository;
import sio.gestionbibliotheque.repositories.EmpruntRepository;
import sio.gestionbibliotheque.repositories.EtudiantRepository;
import sio.gestionbibliotheque.repositories.LivreRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmpruntService
{
    private final EmpruntRepository empruntRepository;
    private final DetailEmpruntRepository detailEmpruntRepository;
    private final LivreRepository livreRepository;
    private final EtudiantRepository etudiantRepository;

    public EmpruntService(EmpruntRepository empruntRepository,
                          DetailEmpruntRepository detailEmpruntRepository,
                          LivreRepository livreRepository,
                          EtudiantRepository etudiantRepository) {
        this.empruntRepository = empruntRepository;
        this.detailEmpruntRepository = detailEmpruntRepository;
        this.livreRepository = livreRepository;
        this.etudiantRepository = etudiantRepository;
    }

    @Transactional
    public boolean enregistrerEmprunt(Etudiant etudiant, List<Livre> livresChoisis) {
        if (etudiant == null || livresChoisis.isEmpty()) {
            return false;
        }

        List<Integer> idsChoisis = new ArrayList<>();

        for (Livre livre : livresChoisis) {
            idsChoisis.add(livre.getId());
        }

        // Revérifier les livres après les avoir verrouillés pour éviter un double emprunt.
        List<Livre> livres = livreRepository.findByIdInOrderByIdAsc(idsChoisis);
        LocalDate aujourdhui = LocalDate.now();
        List<Livre> livresDisponibles = livreRepository.trouverDisponibles(aujourdhui);

        if (livres.size() != livresChoisis.size() || !livresDisponibles.containsAll(livres)) {
            return false;
        }

        Emprunt emprunt = creerEmprunt(etudiant, aujourdhui);
        enregistrerDetails(emprunt, livres);

        return true;
    }

    private Emprunt creerEmprunt(Etudiant etudiant, LocalDate aujourdhui) {
        Emprunt emprunt = new Emprunt();
        emprunt.setUnEtudiant(etudiant);
        emprunt.setDateEmprunt(aujourdhui);

        return empruntRepository.save(emprunt);
    }

    private void enregistrerDetails(Emprunt emprunt, List<Livre> livres) {
        for (Livre livre : livres) {
            DetailEmpruntId id = new DetailEmpruntId();
            id.setNumEmprunt(emprunt.getId());
            id.setNumLivre(livre.getId());

            DetailEmprunt detail = new DetailEmprunt();
            detail.setId(id);
            detail.setUnEmprunt(emprunt);
            detail.setUnLivre(livre);

            detailEmpruntRepository.save(detail);
        }
    }

    public List<StatistiqueEtudiant> compterParEtudiant() {
        List<Etudiant> etudiants = etudiantRepository.findAllByOrderByIdAsc();
        List<StatistiqueEtudiant> statistiques = new ArrayList<>();

        for (Etudiant etudiant : etudiants) {
            long nombreEmprunts = empruntRepository.countByUnEtudiant(etudiant);
            StatistiqueEtudiant statistique = new StatistiqueEtudiant(etudiant.getNom(), nombreEmprunts);
            statistiques.add(statistique);
        }

        return statistiques;
    }
}
