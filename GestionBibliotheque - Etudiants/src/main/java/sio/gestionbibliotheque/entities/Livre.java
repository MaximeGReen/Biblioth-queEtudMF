package sio.gestionbibliotheque.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "livre")
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idLivre", nullable = false)
    private Integer id;

    @Column(name = "titre", length = 200)
    private String titre;

    @Column(name = "annee")
    private Integer annee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "numAuteur")
    private Auteur unAuteur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "numCategorie")
    private Categorie uneCategorie;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {

        this.id = id;
    }

    public String getTitre() {

        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public Integer getAnnee() {
        return annee;
    }

    public void setAnnee(Integer annee) {
        this.annee = annee;
    }

    public Auteur getUnAuteur() {
        return unAuteur;
    }

    public void setUnAuteur(Auteur unAuteur) {
        this.unAuteur = unAuteur;
    }

    public Categorie getUneCategorie() {
        return uneCategorie;
    }

    public void setUneCategorie(Categorie uneCategorie) {
        this.uneCategorie = uneCategorie;
    }

    public String getNomAuteur() {
        if (unAuteur == null) {
            return "";
        }

        return unAuteur.getNom();
    }

    public String getNomCategorie() {
        if (uneCategorie == null) {
            return "";
        }

        return uneCategorie.getLibelle();
    }

}