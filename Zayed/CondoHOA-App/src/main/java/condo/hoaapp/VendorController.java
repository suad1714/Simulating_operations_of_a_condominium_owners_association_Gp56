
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

public class VendorController {

    @FXML private TextField vendorIdField;
    @FXML private TextField companyNameField;
    @FXML private TextField serviceTypeField;
    @FXML private TextField contactPersonField;
    @FXML private TextField phoneField;
    @FXML private TextField contractStartField;
    @FXML private TextField contractEndField;
    @FXML private Label statusLabel;
    @FXML private TableView<Vendor> vendorTable;
    @FXML private TableColumn<Vendor, String> colVendorId;
    @FXML private TableColumn<Vendor, String> colCompanyName;
    @FXML private TableColumn<Vendor, String> colServiceType;
    @FXML private TableColumn<Vendor, String> colContact;
    @FXML private TableColumn<Vendor, String> colPhone;
    @FXML private TableColumn<Vendor, String> colStart;
    @FXML private TableColumn<Vendor, String> colEnd;

    private ObservableList<Vendor> vendorList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colVendorId.setCellValueFactory(new PropertyValueFactory<>("vendorId"));
        colCompanyName.setCellValueFactory(new PropertyValueFactory<>("companyName"));
        colServiceType.setCellValueFactory(new PropertyValueFactory<>("serviceType"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contactPerson"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colStart.setCellValueFactory(new PropertyValueFactory<>("contractStart"));
        colEnd.setCellValueFactory(new PropertyValueFactory<>("contractEnd"));
        loadVendors();
    }

    private void loadVendors() {
        vendorList.clear();
        File f = new File("Vendor.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                vendorList.add((Vendor) ois.readObject());
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        vendorTable.setItems(vendorList);
    }

    @FXML
    public void saveVendorOnClick(ActionEvent actionEvent) {
        String id = vendorIdField.getText().trim();
        String name = companyNameField.getText().trim();
        String svc = serviceTypeField.getText().trim();
        String contact = contactPersonField.getText().trim();
        String phone = phoneField.getText().trim();
        String start = contractStartField.getText().trim();
        String end = contractEndField.getText().trim();

        if (id.isEmpty() || name.isEmpty()) {
            statusLabel.setText("Vendor ID and Company Name are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        Vendor v = new Vendor(id, name, svc, contact, phone, start, end);
        File f = new File("Vendor.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos = (f.exists() && f.length() > 0)
                    ? new AppendableObjectOutputStream(fos)
                    : new ObjectOutputStream(fos);
            oos.writeObject(v);
            oos.close();

            vendorIdField.clear();
            companyNameField.clear();
            serviceTypeField.clear();
            contactPersonField.clear();
            phoneField.clear();
            contractStartField.clear();
            contractEndField.clear();
            loadVendors();

            statusLabel.setText("Vendor saved");
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error saving vendor");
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