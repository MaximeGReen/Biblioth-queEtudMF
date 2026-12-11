package sio.gestionbibliotheque.controllers;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.stereotype.Component;
import sio.gestionbibliotheque.entities.DetailEmprunt;
import sio.gestionbibliotheque.entities.Etudiant;
import sio.gestionbibliotheque.entities.Livre;
import sio.gestionbibliotheque.services.DetailEmpruntService;
import sio.gestionbibliotheque.services.EmpruntService;
import sio.gestionbibliotheque.services.EtudiantService;
import sio.gestionbibliotheque.services.LivreService;

import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

@Component
public class EmpruntController implements Initializable
{
    private final EtudiantService etudiantService;
    private final LivreService livreService;
    private final EmpruntService empruntService;
    private final DetailEmpruntService detailEmpruntService;

    private Alert alert;

    @FXML
    private ComboBox<Etudiant> cboEtudiants;

    @FXML
    private TableView<Livre> tvLivres;
    @FXML
    private TableColumn<Livre, String> tcTitre;

    @FXML
    private TableView<DetailEmprunt> tvEmprunts;
    @FXML
    private TableColumn<DetailEmprunt, Integer> tcNumeroEmprunt;
    @FXML
    private TableColumn<DetailEmprunt, LocalDate> tcDateEmprunt;
    @FXML
    private TableColumn<DetailEmprunt, String> tcNomEtudiant;
    @FXML
    private TableColumn<DetailEmprunt, String> tcTitreLivre;

    public EmpruntController(EtudiantService etudiantService,
                             LivreService livreService,
                             EmpruntService empruntService,
                             DetailEmpruntService detailEmpruntService) {
        this.etudiantService = etudiantService;
        this.livreService = livreService;
        this.empruntService = empruntService;
        this.detailEmpruntService = detailEmpruntService;
    }

    @FXML
    public void emprunterLivre(ActionEvent actionEvent) {
        Etudiant etudiant = cboEtudiants.getValue();
        if (etudiant == null) {
            afficherAlerte("Sélectionner un étudiant");
            return;
        }

        List<Livre> livres = new ArrayList<>(tvLivres.getSelectionModel().getSelectedItems());
        if (livres.isEmpty()) {
            afficherAlerte("Sélectionner un livre");
            return;
        }

        if (!empruntService.enregistrerEmprunt(etudiant, livres)) {
            actualiserTableaux();
            afficherAlerte("Un des livres sélectionnés n'est plus disponible.");
            return;
        }

        actualiserTableaux();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Choix non valide");
        alert.setHeaderText(null);

        configurerTableaux();

        tvLivres.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tvEmprunts.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        cboEtudiants.setItems(FXCollections.observableArrayList(etudiantService.trouverTous()));
        actualiserTableaux();
    }

    private void configurerTableaux() {
        PropertyValueFactory<Livre, String> sourceTitreDisponible = new PropertyValueFactory<>("titre");
        tcTitre.setCellValueFactory(sourceTitreDisponible);

        tvLivres.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        PropertyValueFactory<DetailEmprunt, Integer> sourceNumero = new PropertyValueFactory<>("idEmprunt");
        tcNumeroEmprunt.setCellValueFactory(sourceNumero);

        PropertyValueFactory<DetailEmprunt, LocalDate> sourceDate = new PropertyValueFactory<>("dateEmprunt");
        tcDateEmprunt.setCellValueFactory(sourceDate);

        PropertyValueFactory<DetailEmprunt, String> sourceEtudiant = new PropertyValueFactory<>("nomEtudiant");
        tcNomEtudiant.setCellValueFactory(sourceEtudiant);

        PropertyValueFactory<DetailEmprunt, String> sourceTitreLivre = new PropertyValueFactory<>("nomLivre");
        tcTitreLivre.setCellValueFactory(sourceTitreLivre);
    }

    private void actualiserTableaux() {
        tvLivres.getSelectionModel().clearSelection();

        List<Livre> livresDisponibles = livreService.trouverDisponibles();

        tvLivres.setItems(FXCollections.observableArrayList(livresDisponibles));

        List<DetailEmprunt> historique = detailEmpruntService.trouverHistorique();
        tvEmprunts.setItems(FXCollections.observableArrayList(historique));
    }

    private void afficherAlerte(String message) {
        alert.setContentText(message);
        alert.showAndWait();
    }
}
