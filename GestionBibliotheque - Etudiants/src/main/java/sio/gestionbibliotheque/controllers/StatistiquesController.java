package sio.gestionbibliotheque.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.stereotype.Component;
import sio.gestionbibliotheque.dto.StatistiqueEtudiant;
import sio.gestionbibliotheque.services.EmpruntService;
import sio.gestionbibliotheque.services.LivreService;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

@Component
public class StatistiquesController implements Initializable
{
    private final LivreService livreService;
    private final EmpruntService empruntService;

    @FXML
    private Label lblNbLivres;

    @FXML
    private TableView<StatistiqueEtudiant> tvNbEmpruntsParEtudiant;
    @FXML
    private TableColumn<StatistiqueEtudiant, String> tcNomEtudiant;
    @FXML
    private TableColumn<StatistiqueEtudiant, Long> tcNbEmprunts;

    public StatistiquesController(LivreService livreService, EmpruntService empruntService) {
        this.livreService = livreService;
        this.empruntService = empruntService;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        tcNomEtudiant.setCellValueFactory(new PropertyValueFactory<>("nomEtudiant"));


        tcNbEmprunts.setCellValueFactory(new PropertyValueFactory<>("nbEmprunts"));
        tvNbEmpruntsParEtudiant.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);


        long nombreLivres = livreService.compterLivres();

        lblNbLivres.setText(String.valueOf(nombreLivres));

        List<StatistiqueEtudiant> statistiques = empruntService.compterParEtudiant();

        tvNbEmpruntsParEtudiant.setItems(FXCollections.observableArrayList(statistiques));
    }
}
