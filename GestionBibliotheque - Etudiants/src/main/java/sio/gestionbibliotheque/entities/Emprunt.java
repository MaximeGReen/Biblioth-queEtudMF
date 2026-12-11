package sio.gestionbibliotheque.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "emprunt")
public class Emprunt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEmprunt", nullable = false)
    private Integer id;

    @Column(name = "dateEmprunt")
    private LocalDate dateEmprunt;

    @Column(name = "dateRetour")
    private LocalDate dateRetour;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "numEtudiant")
    private Etudiant unEtudiant;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }

    public void setDateEmprunt(LocalDate dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public LocalDate getDateRetour() {
        return dateRetour;
    }

    public void setDateRetour(LocalDate dateRetour) {
        this.dateRetour = dateRetour;
    }

    public Etudiant getUnEtudiant() {
        return unEtudiant;
    }

    public void setUnEtudiant(Etudiant unEtudiant) {
        this.unEtudiant = unEtudiant;
    }

}