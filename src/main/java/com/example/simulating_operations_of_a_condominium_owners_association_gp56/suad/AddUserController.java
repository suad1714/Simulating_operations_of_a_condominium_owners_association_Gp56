package com.example.simulating_operations_of_a_condominium_owners_association_gp56.suad;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class AddUserController
{
    @javafx.fxml.FXML
    private ComboBox<String> roleComboBox;
    @javafx.fxml.FXML
    private Button logoutButton;
    @javafx.fxml.FXML
    private Button clearButton;
    @javafx.fxml.FXML
    private TextField userIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private TextField fullNameTextField;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private PasswordField passwordField;
    @javafx.fxml.FXML
    private Button saveButton;
    @javafx.fxml.FXML
    private TextField usernameTextField;
    @javafx.fxml.FXML
    private Label statusLabel;

    @javafx.fxml.FXML
    public void initialize() {
        roleComboBox.getItems().addAll("System Administrator", "Inventory Manager", "Maintenance Officer", "Receptionist", "Resident");
        statusComboBox.getItems().addAll("Active", "Inactive");
    }

    @javafx.fxml.FXML
    public void clearButtonOnClick(ActionEvent actionEvent) {
        userIdTextField.clear();
        fullNameTextField.clear();
        usernameTextField.clear();
        passwordField.clear();

        roleComboBox.setValue(null);
        statusComboBox.setValue(null);

        statusLabel.setText("");

    }

    @javafx.fxml.FXML
    public void saveButtonOnClick(ActionEvent actionEvent) {
        try {
            User u = new User(
                    Integer.parseInt(userIdTextField.getText()),
                    fullNameTextField.getText(),
                    usernameTextField.getText(),
                    passwordField.getText(),
                    roleComboBox.getValue(),
                    statusComboBox.getValue()
            );
            File f = new File("User.bin");

            ObjectOutputStream oos;

            if(f.exists()){

                oos = new AppendableObjectOutputStream(
                        new FileOutputStream(f,true)
                );
            }
            else{

                oos = new ObjectOutputStream(
                        new FileOutputStream(f)
                );

            }

            oos.writeObject(u);
            oos.close();

            statusLabel.setText("User Added Successfully.");

        }
        catch(Exception e){

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Failed to Add User.");
            a.show();

        }

    }

    @javafx.fxml.FXML
    public void backButtonOnClick(ActionEvent actionEvent) throws IOException {
        javafx.fxml.FXMLLoader loader =
                new javafx.fxml.FXMLLoader(getClass().getResource("AdminDashboard.fxml"));

        javafx.scene.Scene scene = new javafx.scene.Scene(loader.load());

        javafx.stage.Stage stage =
                (javafx.stage.Stage)((javafx.scene.Node)actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void logoutButtonOnClick(ActionEvent actionEvent) throws IOException {
        javafx.fxml.FXMLLoader loader =
                new javafx.fxml.FXMLLoader(getClass().getResource("LoginView.fxml"));

        javafx.scene.Scene scene = new javafx.scene.Scene(loader.load());

        javafx.stage.Stage stage =
                (javafx.stage.Stage)((javafx.scene.Node)actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
}