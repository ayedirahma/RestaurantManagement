package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert.AlertType;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.net.URL;
import java.util.Optional;

public class Main extends Application {

    private static Stage mainStage;

    @Override
    public void start(Stage primaryStage) {
        mainStage = primaryStage;
        showChoice();
    }

  
    public static void showChoice() {
        Alert choix = new Alert(AlertType.CONFIRMATION);
        choix.setTitle("Choix du profil");
        choix.setHeaderText("Veuillez choisir votre rôle");

        ButtonType btnEtudiant = new ButtonType("Étudiant");
        ButtonType btnStaff = new ButtonType("Staff");

        choix.getButtonTypes().setAll(btnEtudiant, btnStaff);

        Optional<ButtonType> resultat = choix.showAndWait();

        if (resultat.isPresent() && resultat.get() == btnStaff) {
            showStaff();
        } else {
            showEtudiant();
        }
    }

   
    public static void showEtudiant() {
        loadScene("/view/inscription.fxml", "Interface Étudiant");
    }

   
    public static void showStaff() {
        loadScene("/view/staff.fxml", "Interface Staff");
    }

   
    private static void loadScene(String fxml, String title) {
        try {
            Parent root = FXMLLoader.load(Main.class.getResource(fxml));
            Scene scene = new Scene(root, 450, 550);

            URL css = Main.class.getResource("/application.css");
            if (css != null) {
                scene.getStylesheets().add(css.toExternalForm());
            }

            mainStage.setScene(scene);
            mainStage.setTitle(title);
            mainStage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}





