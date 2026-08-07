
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

public class InvoiceController {

    @FXML private TextField invoiceIdField;
    @FXML private TextField unitNumberField;
    @FXML private TextField ownerNameField;
    @FXML private TextField amountField;
    @FXML private TextField dueDateField;
    @FXML private TextField descriptionField;
    @FXML private TextField statusField;
    @FXML private Label statusLabel;
    @FXML private Label emptyStateLabel;
    @FXML private TableView<Invoice> invoiceTable;
    @FXML private TableColumn<Invoice, String> colInvoiceId;
    @FXML private TableColumn<Invoice, String> colUnit;
    @FXML private TableColumn<Invoice, String> colOwnerName;
    @FXML private TableColumn<Invoice, String> colAmount;
    @FXML private TableColumn<Invoice, String> colDueDate;
    @FXML private TableColumn<Invoice, String> colDesc;
    @FXML private TableColumn<Invoice, String> colStatus;

    private ObservableList<Invoice> invoiceList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colInvoiceId.setCellValueFactory(new PropertyValueFactory<>("invoiceId"));
        colUnit.setCellValueFactory(new PropertyValueFactory<>("unitNumber"));
        colOwnerName.setCellValueFactory(new PropertyValueFactory<>("ownerName"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colDesc.setCellValueFactory(new PropertyValueFactory<>("description"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        if (!hasContent("Owner.bin")) {
            emptyStateLabel.setText("Waiting on President module: Owner.bin is empty or missing.");
            emptyStateLabel.setVisible(true);
        } else {
            emptyStateLabel.setVisible(false);
        }
        loadInvoices();
    }

    private boolean hasContent(String filename) {
        File f = new File(filename);
        if (!f.exists() || f.length() == 0) return false;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            ois.readObject();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void loadInvoices() {
        invoiceList.clear();
        File f = new File("Invoice.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                invoiceList.add((Invoice) ois.readObject());
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        invoiceTable.setItems(invoiceList);
    }

    @FXML
    public void saveInvoiceOnClick(ActionEvent actionEvent) {
        if (!hasContent("Owner.bin")) {
            statusLabel.setText("Cannot issue invoice - no owners registered yet");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }
        String id = invoiceIdField.getText().trim();
        String unit = unitNumberField.getText().trim();
        String owner = ownerNameField.getText().trim();
        String amount = amountField.getText().trim();
        String due = dueDateField.getText().trim();
        String desc = descriptionField.getText().trim();
        String status = statusField.getText().trim();

        if (id.isEmpty() || unit.isEmpty() || amount.isEmpty()) {
            statusLabel.setText("Invoice ID, Unit #, and Amount are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        Invoice inv = new Invoice(id, unit, owner, amount, due, desc, status);
        File f = new File("Invoice.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos = (f.exists() && f.length() > 0)
                    ? new AppendableObjectOutputStream(fos)
                    : new ObjectOutputStream(fos);
            oos.writeObject(inv);
            oos.close();

            invoiceIdField.clear();
            unitNumberField.clear();
            ownerNameField.clear();
            amountField.clear();
            dueDateField.clear();
            descriptionField.clear();
            statusField.clear();
            loadInvoices();

            statusLabel.setText("Invoice saved");
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error saving invoice");
            statusLabel.setStyle("-fx-text-fill: red");
            e.printStackTrace();
        }
    }

    @FXML
    public void backButtonOnClick(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("TreasurerDashboardView.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Condo HOA - Treasurer Dashboard");
            stage.setScene(scene);
            stage.show();
            stage.setResizable(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}