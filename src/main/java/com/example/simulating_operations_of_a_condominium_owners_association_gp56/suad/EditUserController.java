package com.example.simulating_operations_of_a_condominium_owners_association_gp56.suad;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.*;

public class EditUserController
{
    @javafx.fxml.FXML
    private Button clearButton;
    @javafx.fxml.FXML
    private TextField userIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private TextField fullNameTextField;
    @javafx.fxml.FXML
    private Button loadButton;
    @javafx.fxml.FXML
    private ComboBox<String> roleComboBox;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private Button updateButton;
    @javafx.fxml.FXML
    private Button logoutButton;
    @javafx.fxml.FXML
    private TextField usernameTextField;

    @javafx.fxml.FXML
    public void initialize() {
        roleComboBox.getItems().addAll("System Administrator", "Inventory Manager", "Maintenance Officer", "Receptionist", "Resident");
        statusComboBox.getItems().addAll("Active", "Inactive");

    }

    @javafx.fxml.FXML
    public void loadButtonOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearButtonOnClick(ActionEvent actionEvent) {
        userIdTextField.clear();
        fullNameTextField.clear();
        usernameTextField.clear();

        roleComboBox.setValue(null);
        statusComboBox.setValue(null);

    }

    @javafx.fxml.FXML
    public void backButtonOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("AdminDashboard.fxml"));

        Scene scene = new Scene(loader.load());

        Stage stage =
                (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void updateButtonOnClick(ActionEvent actionEvent) {
        File inputFile = new File("User.bin");
        File tempFile = new File("Temp.bin");

        try{

            ObjectInputStream ois =
                    new ObjectInputStream(new FileInputStream(inputFile));

            ObjectOutputStream oos =
                    new ObjectOutputStream(new FileOutputStream(tempFile));

            while(true){

                User u = (User) ois.readObject();

                if(u.getUserId() == Integer.parseInt(userIdTextField.getText())){

                    u.setFullName(fullNameTextField.getText());
                    u.setUsername(usernameTextField.getText());
                    u.setRole(roleComboBox.getValue());
                    u.setStatus(statusComboBox.getValue());

                }

                oos.writeObject(u);

            }

        }
        catch(EOFException e){

        }
        catch(Exception e){

            e.printStackTrace();

        }

        inputFile.delete();
        tempFile.renameTo(inputFile);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("User Updated Successfully.");
        alert.showAndWait();

    }

    @javafx.fxml.FXML
    public void logoutButtonOnClick(ActionEvent actionEvent) throws IOException {

        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("LoginView.fxml"));

        Scene scene = new Scene(loader.load());

        Stage stage =
                (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();

    }
}