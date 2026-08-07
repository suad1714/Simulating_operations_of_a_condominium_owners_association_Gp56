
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

public class BankReconciliationController {

    @FXML private TextField reconciliationIdField;
    @FXML private TextField monthField;
    @FXML private TextField bookBalanceField;
    @FXML private TextField bankBalanceField;
    @FXML private TextField differenceField;
    @FXML private TextField statusField;
    @FXML private TextField reconciledByField;
    @FXML private TextField reconciledDateField;
    @FXML private Label statusLabel;
    @FXML private TableView<BankReconciliation> reconciliationTable;
    @FXML private TableColumn<BankReconciliation, String> colReconId;
    @FXML private TableColumn<BankReconciliation, String> colMonth;
    @FXML private TableColumn<BankReconciliation, String> colBook;
    @FXML private TableColumn<BankReconciliation, String> colBank;
    @FXML private TableColumn<BankReconciliation, String> colDiff;
    @FXML private TableColumn<BankReconciliation, String> colReconStatus;
    @FXML private TableColumn<BankReconciliation, String> colReconciledBy;
    @FXML private TableColumn<BankReconciliation, String> colReconDate;

    private ObservableList<BankReconciliation> reconList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colReconId.setCellValueFactory(new PropertyValueFactory<>("reconciliationId"));
        colMonth.setCellValueFactory(new PropertyValueFactory<>("month"));
        colBook.setCellValueFactory(new PropertyValueFactory<>("bookBalance"));
        colBank.setCellValueFactory(new PropertyValueFactory<>("bankBalance"));
        colDiff.setCellValueFactory(new PropertyValueFactory<>("difference"));
        colReconStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colReconciledBy.setCellValueFactory(new PropertyValueFactory<>("reconciledBy"));
        colReconDate.setCellValueFactory(new PropertyValueFactory<>("reconciledDate"));
        loadReconciliations();
    }

    private void loadReconciliations() {
        reconList.clear();
        File f = new File("BankReconciliation.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                reconList.add((BankReconciliation) ois.readObject());
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        reconciliationTable.setItems(reconList);
    }

    @FXML
    public void saveReconciliationOnClick(ActionEvent actionEvent) {
        String id = reconciliationIdField.getText().trim();
        String month = monthField.getText().trim();
        String book = bookBalanceField.getText().trim();
        String bank = bankBalanceField.getText().trim();
        String diff = differenceField.getText().trim();
        String status = statusField.getText().trim();
        String by = reconciledByField.getText().trim();
        String date = reconciledDateField.getText().trim();

        if (id.isEmpty() || month.isEmpty()) {
            statusLabel.setText("Recon ID and Month are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        BankReconciliation r = new BankReconciliation(id, month, book, bank, diff, status, by, date);
        File f = new File("BankReconciliation.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos = (f.exists() && f.length() > 0)
                    ? new AppendableObjectOutputStream(fos)
                    : new ObjectOutputStream(fos);
            oos.writeObject(r);
            oos.close();

            reconciliationIdField.clear();
            monthField.clear();
            bookBalanceField.clear();
            bankBalanceField.clear();
            differenceField.clear();
            statusField.clear();
            reconciledByField.clear();
            reconciledDateField.clear();
            loadReconciliations();

            statusLabel.setText("Reconciliation saved");
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error saving reconciliation");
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