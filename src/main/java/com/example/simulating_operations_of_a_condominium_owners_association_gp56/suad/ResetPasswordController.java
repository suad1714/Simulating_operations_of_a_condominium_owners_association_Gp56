package com.example.simulating_operations_of_a_condominium_owners_association_gp56.suad;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.*;

public class ResetPasswordController
{
    @javafx.fxml.FXML
    private Button searchButton;
    @javafx.fxml.FXML
    private Button resetPasswordButton;
    @javafx.fxml.FXML
    private Button clearButton;
    @javafx.fxml.FXML
    private PasswordField newPasswordField;
    @javafx.fxml.FXML
    private TextField userIdTextField;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private Button logoutButton;
    @javafx.fxml.FXML
    private TextField usernameTextField;
    @javafx.fxml.FXML
    private PasswordField confirmPasswordField;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void clearButtonOnClick(ActionEvent actionEvent) {
        userIdTextField.clear();
        usernameTextField.clear();
        newPasswordField.clear();
        confirmPasswordField.clear();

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
    public void resetPasswordButtonOnClick(ActionEvent actionEvent)  {
        if(!newPasswordField.getText().equals(confirmPasswordField.getText())){

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Passwords do not match.");
            a.show();

            return;

        }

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

                    u.setPassword(newPasswordField.getText());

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

        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Password Reset Successfully.");
        a.show();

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

    @javafx.fxml.FXML
    public void searchButtonOnClick(ActionEvent actionEvent) {
        File f = new File("User.bin");

        if (!f.exists()) {
            return;
        }

        try {

            ObjectInputStream ois =
                    new ObjectInputStream(new FileInputStream(f));

            while (true) {

                User u = (User) ois.readObject();

                if (u.getUserId() == Integer.parseInt(userIdTextField.getText())) {

                    usernameTextField.setText(u.getUsername());

                    break;

                }

            }

            ois.close();

        } catch (EOFException e) {

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("User Not Found.");
            a.show();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}