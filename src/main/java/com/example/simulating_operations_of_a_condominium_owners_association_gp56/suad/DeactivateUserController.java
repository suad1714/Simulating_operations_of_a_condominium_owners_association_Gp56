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

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DeactivateUserController
{
    @javafx.fxml.FXML
    private Button logoutButton;
    @javafx.fxml.FXML
    private Button clearButton;
    @javafx.fxml.FXML
    private TextField userIdTextField;
    @javafx.fxml.FXML
    private TextField fullNameTextField;
    @javafx.fxml.FXML
    private TextField statusTextField;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private ComboBox<String> reasonComboBox;
    @javafx.fxml.FXML
    private TextField usernameTextField;
    @javafx.fxml.FXML
    private Button deactivateButton;
    @javafx.fxml.FXML
    private Button searchButton;

    @javafx.fxml.FXML
    public void initialize() {
        reasonComboBox.getItems().addAll("Resigned", "Violation","Duplicate Account","Inactive User","Other");

    }

    @javafx.fxml.FXML
    public void clearButtonOnClick(ActionEvent actionEvent) {
        userIdTextField.clear();
        fullNameTextField.clear();
        usernameTextField.clear();
        statusTextField.clear();

        reasonComboBox.setValue(null);
    }

    @javafx.fxml.FXML
    public void deactivateButtonOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backButtonOnClick(ActionEvent actionEvent) {

        try{

            FXMLLoader loader =
                    new FXMLLoader(getClass().getResource("AdminDashboard.fxml"));

            Scene scene = new Scene(loader.load());

            Stage stage =
                    (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

            stage.setScene(scene);
            stage.show();

        }
        catch(Exception e){

            e.printStackTrace();

        }
    }

    @javafx.fxml.FXML
    public void logoutButtonOnClick(ActionEvent actionEvent) {
        try {

            FXMLLoader loader =
                    new FXMLLoader(getClass().getResource("LoginView.fxml"));

            Scene scene = new Scene(loader.load());

            Stage stage =
                    (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    @javafx.fxml.FXML
    public void searchButtonOnClick(ActionEvent actionEvent) {
        File f = new File("User.bin");

        if(!f.exists()){
            return;
        }

        try{

            ObjectInputStream ois =
                    new ObjectInputStream(new FileInputStream(f));

            while(true){

                User u = (User) ois.readObject();

                if(u.getUserId() == Integer.parseInt(userIdTextField.getText())){

                    fullNameTextField.setText(u.getFullName());
                    usernameTextField.setText(u.getUsername());
                    statusTextField.setText(u.getStatus());

                    break;

                }

            }

            ois.close();

        }
        catch(EOFException e){

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("User Not Found.");
            a.show();

        }
        catch(Exception e) {

            e.printStackTrace();


        }
    }
}