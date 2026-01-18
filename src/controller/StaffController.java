package controller;

import java.time.LocalDate;

import application.Main;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import model.Menu;
import service.ServiceRestaurant;

public class StaffController {

    
    @FXML
    private Label lblNbEtudiants;

    @FXML
    private Label lblNbStaff;

    
    @FXML
    private TextField txtRepas;

    @FXML
    private TextArea txtMenu;

   
    @FXML
    private void afficherDashboard() {
        lblNbEtudiants.setText(
            String.valueOf(ServiceRestaurant.getNombreReservations())
        );

        lblNbStaff.setText(
            String.valueOf(ServiceRestaurant.getNombreStaff())
        );
    }

    
    @FXML
    private void ajouterMenu() {
        if (txtRepas.getText().isEmpty()) {
            afficherErreur("Veuillez saisir le repas.");
            return;
        }

        Menu menu = new Menu(LocalDate.now(), txtRepas.getText());
        ServiceRestaurant.ajouterMenu(menu);

        afficherInfo("Menu ajouté avec succès.");
        txtRepas.clear();
    }

   
    @FXML
    private void voirMenu() {
        txtMenu.clear();

        if (ServiceRestaurant.getMenus().isEmpty()) {
            txtMenu.setText("Aucun menu disponible.");
            return;
        }

        for (Menu m : ServiceRestaurant.getMenus()) {
            txtMenu.appendText(
                "Date : " + m.getDate() + "\n" +
                "Repas : " + m.getRepas() + "\n" +
                "-----------------------------\n"
            );
        }
    }

  
    @FXML
    private void retour() {
        try {
            Main.showChoice();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    private void afficherErreur(String msg) {
        txtMenu.setText("❌ " + msg);
    }

    private void afficherInfo(String msg) {
        txtMenu.setText("✅ " + msg);
    }
}

