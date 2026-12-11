package sio.gestionbibliotheque.controllers;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.stereotype.Component;
import sio.gestionbibliotheque.entities.Auteur;
import sio.gestionbibliotheque.entities.Categorie;
import sio.gestionbibliotheque.entities.Livre;
import sio.gestionbibliotheque.services.AuteurService;
import sio.gestionbibliotheque.services.CategorieService;
import sio.gestionbibliotheque.services.LivreService;

import java.net.URL;
import java.util.ResourceBundle;

@Component
public class LivreController implements Initializable {

    private final AuteurService auteurService;
    private final CategorieService categorieService;
    private final LivreService livreService;

    private Alert alert;

    @FXML
    private TextField txtTitre;
    @FXML
    private TextField txtAnnee;

    @FXML
    private ComboBox<Auteur> cboAuteurs;
    @FXML
    private ComboBox<Categorie> cboCategories;

    @FXML
    private TableView<Livre> tvLivres;
    @FXML
    private TableColumn<Livre, Integer> tcId;
    @FXML
    private TableColumn<Livre, String> tcTitre;
    @FXML
    private TableColumn<Livre, Integer> tcAnnee;
    @FXML
    private TableColumn<Livre, String> tcAuteur;
    @FXML
    private TableColumn<Livre, String> tcCategorie;

    public LivreController(AuteurService auteurService,
                           CategorieService categorieService,
                           LivreService livreService) {
        this.auteurService = auteurService;
        this.categorieService = categorieService;
        this.livreService = livreService;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Choix non valide");
        alert.setHeaderText(null);

        configurerTableau();

        cboAuteurs.setItems(FXCollections.observableArrayList(auteurService.trouverTous()));
        cboCategories.setItems(FXCollections.observableArrayList(categorieService.trouverTous()));
        actualiserLivres();
    }

    private void configurerTableau() {
        tcId.setCellValueFactory(new PropertyValueFactory<>("id"));
        tcTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        tcAnnee.setCellValueFactory(new PropertyValueFactory<>("annee"));
        tcAuteur.setCellValueFactory(new PropertyValueFactory<>("nomAuteur"));
        tcCategorie.setCellValueFactory(new PropertyValueFactory<>("nomCategorie"));

        tvLivres.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    @FXML
    public void ajouterLivre(ActionEvent actionEvent) {
        String titre = txtTitre.getText().trim();
        if (titre.isEmpty()) {
            afficherAlerte("Saisir le titre du livre");
            return;
        }

        if (titre.length() > 200) {
            afficherAlerte("Le titre ne doit pas dépasser 200 caractères");
            return;
        }

        Integer annee = lireAnnee();
        if (annee == null) {
            return;
        }

        Auteur auteur = cboAuteurs.getValue();
        if (auteur == null) {
            afficherAlerte("Sélectionner un auteur");
            return;
        }

        Categorie categorie = cboCategories.getValue();
        if (categorie == null) {
            afficherAlerte("Sélectionner une catégorie");
            return;
        }

        livreService.ajouterLivre(titre, annee, auteur, categorie);
        actualiserLivres();
    }

    private Integer lireAnnee() {
        String texteAnnee = txtAnnee.getText().trim();

        if (texteAnnee.isEmpty()) {
            afficherAlerte("Saisir l'année du livre");
            return null;
        }

        try {
            return Integer.parseInt(texteAnnee);
        } catch (NumberFormatException exception) {
            afficherAlerte("L'année du livre doit être un nombre entier");
            return null;
        }
    }

    private void actualiserLivres() {
        tvLivres.setItems(FXCollections.observableArrayList(livreService.trouverTous()));
    }

    private void afficherAlerte(String message) {
        alert.setContentText(message);
        alert.showAndWait();
    }
}
