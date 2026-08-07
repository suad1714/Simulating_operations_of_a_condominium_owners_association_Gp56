
package condo.hoaapp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class OwnerController {

    @FXML private TextField ownerIdField;
    @FXML private TextField unitNumberField;
    @FXML private TextField fullNameField;
    @FXML private TextField phoneField;
    @FXML private TextField emailField;
    @FXML private Label statusLabel;
    @FXML private TableView<Owner> ownerTable;
    @FXML private TableColumn<Owner, String> colOwnerId;
    @FXML private TableColumn<Owner, String> colUnitNumber;
    @FXML private TableColumn<Owner, String> colFullName;
    @FXML private TableColumn<Owner, String> colPhone;
    @FXML private TableColumn<Owner, String> colEmail;

    private ObservableList<Owner> ownerList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colOwnerId.setCellValueFactory(new PropertyValueFactory<>("ownerId"));
        colUnitNumber.setCellValueFactory(new PropertyValueFactory<>("unitNumber"));
        colFullName.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        loadOwners();
    }

    private void loadOwners() {
        ownerList.clear();
        File f = new File("Owner.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                Owner o = (Owner) ois.readObject();
                ownerList.add(o);
            }
        } catch (EOFException eof) {

        } catch (Exception e) {
            e.printStackTrace();
        }
        ownerTable.setItems(ownerList);
    }

    @FXML
    public void saveOwnerOnClick(ActionEvent actionEvent) {
        String ownerId = ownerIdField.getText().trim();
        String unitNumber = unitNumberField.getText().trim();
        String fullName = fullNameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();

        if (ownerId.isEmpty() || fullName.isEmpty()) {
            statusLabel.setText("Owner ID and Full Name are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        Owner newOwner = new Owner(ownerId, unitNumber, fullName, phone, email);
        File f = new File("Owner.bin");

        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos;
            if (f.exists() && f.length() > 0) {
                oos = new AppendableObjectOutputStream(fos);
            } else {
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(newOwner);
            oos.close();

            ownerIdField.clear();
            unitNumberField.clear();
            fullNameField.clear();
            phoneField.clear();
            emailField.clear();
            loadOwners();

            statusLabel.setText("Owner saved successfully");
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error saving owner");
            statusLabel.setStyle("-fx-text-fill: red");
            e.printStackTrace();
        }
    }

    @FXML
    public void backButtonOnClick(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("PresidentDashboardView.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Condo HOA - President Dashboard");
            stage.setScene(scene);
            stage.show();
            stage.setResizable(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}