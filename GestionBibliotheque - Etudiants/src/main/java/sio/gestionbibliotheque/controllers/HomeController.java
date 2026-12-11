package sio.gestionbibliotheque.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import org.springframework.stereotype.Component;
import sio.gestionbibliotheque.BibliothequeApplication;

import java.io.IOException;

@Component
public class HomeController {

    @javafx.fxml.FXML
    private StackPane contenu;

    @javafx.fxml.FXML
    public void afficherLivres(ActionEvent actionEvent) throws IOException {
        chargerVue("livres-view.fxml");
    }

    @javafx.fxml.FXML
    public void afficherEmprunt(ActionEvent actionEvent) throws IOException {
        chargerVue("emprunts-view.fxml");
    }

    private void chargerVue(String vue) throws IOException {
        FXMLLoader loader = new FXMLLoader(BibliothequeApplication.class.getResource(vue));
        loader.setControllerFactory(BibliothequeApplication.getSpringContext()::getBean);
        Parent root = loader.load();
        contenu.getChildren().setAll(root);
    }

    public void afficherStatistiques(ActionEvent actionEvent) throws IOException {
        chargerVue("statistiques-view.fxml");
    }
}
