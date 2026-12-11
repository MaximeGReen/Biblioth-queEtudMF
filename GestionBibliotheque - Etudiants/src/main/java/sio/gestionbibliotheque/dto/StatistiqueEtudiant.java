package sio.gestionbibliotheque.dto;

public class StatistiqueEtudiant {
    private final String nomEtudiant;
    private final Long nbEmprunts;

    public StatistiqueEtudiant(String nomEtudiant, Long nbEmprunts) {
        this.nomEtudiant = nomEtudiant;
        this.nbEmprunts = nbEmprunts;
    }

    public String getNomEtudiant() {
        return nomEtudiant;
    }

    public Long getNbEmprunts() {
        return nbEmprunts;
    }
}
