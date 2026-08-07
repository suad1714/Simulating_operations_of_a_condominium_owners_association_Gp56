
package condo.hoaapp;

import javafx.event.ActionEvent;

import javafx.fxml.FXML;

import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;

import javafx.scene.Node;

import javafx.scene.control.Label;

import javafx.scene.control.PasswordField;

import javafx.scene.control.TextField;

import javafx.stage.Stage;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;


public class LoginController {

    @FXML
    private TextField usernameTextField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;



    @FXML
    public void initialize() {

        File userFile = new File("User.bin");

        if (!userFile.exists()) {
            try {
                FileOutputStream fos = new FileOutputStream(userFile, true);
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                oos.writeObject(new User("president", "president123", "President"));
                oos.writeObject(new User("treasurer", "treasurer123", "Treasurer"));
                oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    public void loginButtonOnClick(ActionEvent actionEvent) {

        String username = usernameTextField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Error: All fields must be filled out!");
            errorLabel.setStyle("-fx-text-fill: red");
            return;
        }

        boolean loginSuccess = false;

        String detectedRole = "";

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("User.bin"))) {

            while (true) {
                User u = (User) ois.readObject();

                if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                    loginSuccess = true;
                    detectedRole = u.getRole();
                    break;
                }
            }
        } catch (EOFException eof) {

        } catch (Exception e) {
            errorLabel.setText("Error: could not read User.bin!");
            errorLabel.setStyle("-fx-text-fill: red");
            e.printStackTrace();
            return;
        }

        if (loginSuccess) {

            String fxmlFilename = "";

            if (detectedRole.equalsIgnoreCase("President")) {
                fxmlFilename = "PresidentDashboardView.fxml";
            } else if (detectedRole.equalsIgnoreCase("Treasurer")) {
                fxmlFilename = "TreasurerDashboardView.fxml";
            } else {
                errorLabel.setText("Dashboard for this role is missing!");
                errorLabel.setStyle("-fx-text-fill: red");
                return;
            }

            try {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxmlFilename));
                Scene dashboardScene = new Scene(fxmlLoader.load());

                Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

                stage.setTitle("Condo HOA - " + detectedRole + " Dashboard");

                stage.setScene(dashboardScene);
                stage.show();
                stage.setResizable(false);
            } catch (Exception e) {
                errorLabel.setText("Error loading dashboard!");
                errorLabel.setStyle("-fx-text-fill: red");
                e.printStackTrace();
            }
        } else {

            errorLabel.setText("Incorrect Username or Password");
            errorLabel.setStyle("-fx-text-fill: red");
        }
    }
}