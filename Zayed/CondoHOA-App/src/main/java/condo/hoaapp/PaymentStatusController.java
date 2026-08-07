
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

public class PaymentStatusController {

    @FXML private TextField paymentIdField;
    @FXML private TextField invoiceIdField;
    @FXML private TextField unitNumberField;
    @FXML private TextField ownerNameField;
    @FXML private TextField amountField;
    @FXML private TextField paidDateField;
    @FXML private TextField methodField;
    @FXML private TextField statusField;
    @FXML private Label statusLabel;
    @FXML private TableView<PaymentStatus> paymentTable;
    @FXML private TableColumn<PaymentStatus, String> colPaymentId;
    @FXML private TableColumn<PaymentStatus, String> colInvoiceId;
    @FXML private TableColumn<PaymentStatus, String> colUnit;
    @FXML private TableColumn<PaymentStatus, String> colOwnerName;
    @FXML private TableColumn<PaymentStatus, String> colAmount;
    @FXML private TableColumn<PaymentStatus, String> colPaidDate;
    @FXML private TableColumn<PaymentStatus, String> colMethod;
    @FXML private TableColumn<PaymentStatus, String> colStatus;

    private ObservableList<PaymentStatus> paymentList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colPaymentId.setCellValueFactory(new PropertyValueFactory<>("paymentId"));
        colInvoiceId.setCellValueFactory(new PropertyValueFactory<>("invoiceId"));
        colUnit.setCellValueFactory(new PropertyValueFactory<>("unitNumber"));
        colOwnerName.setCellValueFactory(new PropertyValueFactory<>("ownerName"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colPaidDate.setCellValueFactory(new PropertyValueFactory<>("paidDate"));
        colMethod.setCellValueFactory(new PropertyValueFactory<>("method"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadPayments();
    }

    private void loadPayments() {
        paymentList.clear();
        File f = new File("PaymentStatus.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                paymentList.add((PaymentStatus) ois.readObject());
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        paymentTable.setItems(paymentList);
    }

    @FXML
    public void savePaymentOnClick(ActionEvent actionEvent) {
        String id = paymentIdField.getText().trim();
        String invId = invoiceIdField.getText().trim();
        String unit = unitNumberField.getText().trim();
        String owner = ownerNameField.getText().trim();
        String amount = amountField.getText().trim();
        String paidDate = paidDateField.getText().trim();
        String method = methodField.getText().trim();
        String status = statusField.getText().trim();

        if (id.isEmpty() || invId.isEmpty()) {
            statusLabel.setText("Payment ID and Invoice ID are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        PaymentStatus p = new PaymentStatus(id, invId, unit, owner, amount, paidDate, method, status);
        File f = new File("PaymentStatus.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos = (f.exists() && f.length() > 0)
                    ? new AppendableObjectOutputStream(fos)
                    : new ObjectOutputStream(fos);
            oos.writeObject(p);
            oos.close();

            paymentIdField.clear();
            invoiceIdField.clear();
            unitNumberField.clear();
            ownerNameField.clear();
            amountField.clear();
            paidDateField.clear();
            methodField.clear();
            statusField.clear();
            loadPayments();

            statusLabel.setText("Payment status saved");
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error saving payment");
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