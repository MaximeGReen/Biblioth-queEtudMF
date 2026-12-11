package sio.gestionbibliotheque;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import java.io.IOException;

@SpringBootApplication
public class BibliothequeApplication extends Application {

    // Ajouter cet objet
    private static ConfigurableApplicationContext springContext;

    public static ConfigurableApplicationContext getSpringContext() {
        return springContext;
    }

    // Ajouter cette méthode
    @Override
    public void init() {
        springContext = new SpringApplicationBuilder(BibliothequeApplication.class).run();
    }

    // Ajouter cette méthode
    @Override
    public void stop() {
        springContext.close();
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(BibliothequeApplication.class.getResource("home-view.fxml"));
        fxmlLoader.setControllerFactory(springContext::getBean);
        Scene scene = new Scene(fxmlLoader.load());

        scene.getStylesheets().add(
                getClass()
                        .getResource("/css/styles.css")
                        .toExternalForm()
        );
        scene.getStylesheets().add(
                getClass()
                        .getResource("/css/dashboard.css")
                        .toExternalForm()
        );
        stage.setTitle("Bibliothèque");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
}
