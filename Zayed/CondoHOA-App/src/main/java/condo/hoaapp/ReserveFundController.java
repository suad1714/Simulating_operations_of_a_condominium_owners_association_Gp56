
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

public class ReserveFundController {

    @FXML private TextField entryIdField;
    @FXML private TextField dateField;
    @FXML private TextField typeField;
    @FXML private TextField amountField;
    @FXML private TextField balanceField;
    @FXML private TextField purposeField;
    @FXML private TextField approvedByField;
    @FXML private Label statusLabel;
    @FXML private TableView<ReserveFund> reserveTable;
    @FXML private TableColumn<ReserveFund, String> colEntryId;
    @FXML private TableColumn<ReserveFund, String> colReserveDate;
    @FXML private TableColumn<ReserveFund, String> colReserveType;
    @FXML private TableColumn<ReserveFund, String> colReserveAmount;
    @FXML private TableColumn<ReserveFund, String> colReserveBalance;
    @FXML private TableColumn<ReserveFund, String> colPurpose;
    @FXML private TableColumn<ReserveFund, String> colApprovedBy;

    private ObservableList<ReserveFund> reserveList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colEntryId.setCellValueFactory(new PropertyValueFactory<>("entryId"));
        colReserveDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colReserveType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colReserveAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colReserveBalance.setCellValueFactory(new PropertyValueFactory<>("balance"));
        colPurpose.setCellValueFactory(new PropertyValueFactory<>("purpose"));
        colApprovedBy.setCellValueFactory(new PropertyValueFactory<>("approvedBy"));
        loadReserve();
    }

    private void loadReserve() {
        reserveList.clear();
        File f = new File("ReserveFund.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                reserveList.add((ReserveFund) ois.readObject());
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        reserveTable.setItems(reserveList);
    }

    @FXML
    public void saveReserveOnClick(ActionEvent actionEvent) {
        String id = entryIdField.getText().trim();
        String date = dateField.getText().trim();
        String type = typeField.getText().trim();
        String amount = amountField.getText().trim();
        String balance = balanceField.getText().trim();
        String purpose = purposeField.getText().trim();
        String by = approvedByField.getText().trim();

        if (id.isEmpty() || amount.isEmpty()) {
            statusLabel.setText("Entry ID and Amount are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        ReserveFund r = new ReserveFund(id, date, type, amount, balance, purpose, by);
        File f = new File("ReserveFund.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos = (f.exists() && f.length() > 0)
                    ? new AppendableObjectOutputStream(fos)
                    : new ObjectOutputStream(fos);
            oos.writeObject(r);
            oos.close();

            entryIdField.clear();
            dateField.clear();
            typeField.clear();
            amountField.clear();
            balanceField.clear();
            purposeField.clear();
            approvedByField.clear();
            loadReserve();

            statusLabel.setText("Reserve entry saved");
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error saving reserve entry");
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