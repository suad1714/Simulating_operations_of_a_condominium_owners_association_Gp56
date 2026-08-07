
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

public class TransactionController {

    @FXML private TextField transactionIdField;
    @FXML private TextField dateField;
    @FXML private TextField typeField;
    @FXML private TextField descriptionField;
    @FXML private TextField amountField;
    @FXML private TextField categoryField;
    @FXML private Label statusLabel;
    @FXML private TableView<Transaction> transactionTable;
    @FXML private TableColumn<Transaction, String> colTxnId;
    @FXML private TableColumn<Transaction, String> colDate;
    @FXML private TableColumn<Transaction, String> colType;
    @FXML private TableColumn<Transaction, String> colDesc;
    @FXML private TableColumn<Transaction, String> colAmount;
    @FXML private TableColumn<Transaction, String> colCategory;

    private ObservableList<Transaction> txnList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colTxnId.setCellValueFactory(new PropertyValueFactory<>("transactionId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colDesc.setCellValueFactory(new PropertyValueFactory<>("description"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        loadTransactions();
    }

    private void loadTransactions() {
        txnList.clear();
        File f = new File("Transaction.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                txnList.add((Transaction) ois.readObject());
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        transactionTable.setItems(txnList);
    }

    @FXML
    public void saveTransactionOnClick(ActionEvent actionEvent) {
        String id = transactionIdField.getText().trim();
        String date = dateField.getText().trim();
        String type = typeField.getText().trim();
        String desc = descriptionField.getText().trim();
        String amount = amountField.getText().trim();
        String cat = categoryField.getText().trim();

        if (id.isEmpty() || amount.isEmpty()) {
            statusLabel.setText("Transaction ID and Amount are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        Transaction t = new Transaction(id, date, type, desc, amount, cat);
        File f = new File("Transaction.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos = (f.exists() && f.length() > 0)
                    ? new AppendableObjectOutputStream(fos)
                    : new ObjectOutputStream(fos);
            oos.writeObject(t);
            oos.close();

            transactionIdField.clear();
            dateField.clear();
            typeField.clear();
            descriptionField.clear();
            amountField.clear();
            categoryField.clear();
            loadTransactions();

            statusLabel.setText("Transaction saved");
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error saving transaction");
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