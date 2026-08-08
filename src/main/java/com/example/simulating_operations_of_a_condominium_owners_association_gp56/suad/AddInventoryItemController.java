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

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class AddInventoryItemController
{
    @javafx.fxml.FXML
    private TextField itemIdTextField;
    @javafx.fxml.FXML
    private TextField itemNameTextField;
    @javafx.fxml.FXML
    private ComboBox<String> categoryComboBox;
    @javafx.fxml.FXML
    private Button clearButton;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private Button logoutButton;
    @javafx.fxml.FXML
    private Button saveButton;
    @javafx.fxml.FXML
    private TextField quantityTextField;

    @javafx.fxml.FXML
    public void initialize() {
        categoryComboBox.getItems().addAll(  "Electrical","Plumbing","Cleaning", "Office","Safety","Other");
        statusComboBox.getItems().addAll("Available", "Out of Stock");
    }

    @javafx.fxml.FXML
    public void clearButtonOnClick(ActionEvent actionEvent) {
        itemIdTextField.clear();
        itemNameTextField.clear();
        quantityTextField.clear();

        categoryComboBox.setValue(null);
        statusComboBox.setValue(null);
    }

    @javafx.fxml.FXML
    public void saveButtonOnClick(ActionEvent actionEvent) {
        try {

            InventoryItem item = new InventoryItem(

                    Integer.parseInt(itemIdTextField.getText()),
                    itemNameTextField.getText(),
                    Integer.parseInt(quantityTextField.getText()),
                    categoryComboBox.getValue(),
                    statusComboBox.getValue()

            );

            File f = new File("Inventory.bin");

            ObjectOutputStream oos;

            if (f.exists()) {

                oos = new AppendableObjectOutputStream(
                        new FileOutputStream(f, true)
                );

            } else {

                oos = new ObjectOutputStream(
                        new FileOutputStream(f)
                );

            }

            oos.writeObject(item);
            oos.close();

            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("Inventory Item Added Successfully.");
            a.show();

        } catch (Exception e) {

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Failed to Add Inventory Item.");
            a.show();

        }
    }

    @javafx.fxml.FXML
    public void backButtonOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("InventoryDashboard.fxml"));

        Scene scene = new Scene(loader.load());

        Stage stage =
                (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void logoutButtonOnClick(ActionEvent actionEvent)  throws IOException {
        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("LoginView.fxml"));

        Scene scene = new Scene(loader.load());

        Stage stage =
                (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
}