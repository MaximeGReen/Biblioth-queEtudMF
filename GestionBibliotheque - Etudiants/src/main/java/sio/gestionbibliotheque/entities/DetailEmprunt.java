package sio.gestionbibliotheque.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "detailEmprunt")
public class DetailEmprunt {
    @EmbeddedId
    private DetailEmpruntId id;

    @MapsId("numEmprunt")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "numEmprunt", nullable = false)
    private Emprunt unEmprunt;

    @MapsId("numLivre")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "numLivre", nullable = false)
    private Livre unLivre;

    public DetailEmpruntId getId() {
        return id;
    }

    public void setId(DetailEmpruntId id) {
        this.id = id;
    }

    public Emprunt getUnEmprunt() {
        return unEmprunt;
    }

    public void setUnEmprunt(Emprunt unEmprunt) {
        this.unEmprunt = unEmprunt;
    }

    public Livre getUnLivre() {
        return unLivre;
    }

    public void setUnLivre(Livre unLivre) {
        this.unLivre = unLivre;
    }

    public Integer getIdEmprunt() {
        return unEmprunt.getId();
    }

    public LocalDate getDateEmprunt() {
        return unEmprunt.getDateEmprunt();
    }

    public String getNomEtudiant() {
        Etudiant etudiant = unEmprunt.getUnEtudiant();

        if (etudiant == null) {
            return "";
        }

        return etudiant.getNom();
    }

    public String getNomLivre() {
        return unLivre.getTitre();
    }

}