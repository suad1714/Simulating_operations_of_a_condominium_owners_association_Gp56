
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
import java.util.ArrayList;
import java.util.List;




public class ExpenditureApprovalController {

    @FXML private TextField approvalIdField;
    @FXML private TextField transactionIdField;
    @FXML private TextField descriptionField;
    @FXML private TextField amountField;
    @FXML private TextField decidedByField;
    @FXML private Label statusLabel;
    @FXML private Label emptyStateLabel;
    @FXML private TableView<ExpenditureApproval> approvalTable;
    @FXML private TableColumn<ExpenditureApproval, String> colApprovalId;
    @FXML private TableColumn<ExpenditureApproval, String> colTxnId;
    @FXML private TableColumn<ExpenditureApproval, String> colDescription;
    @FXML private TableColumn<ExpenditureApproval, Double> colAmount;
    @FXML private TableColumn<ExpenditureApproval, String> colStatus;
    @FXML private TableColumn<ExpenditureApproval, String> colDecidedBy;

    private ObservableList<ExpenditureApproval> approvalList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colApprovalId.setCellValueFactory(new PropertyValueFactory<>("approvalId"));
        colTxnId.setCellValueFactory(new PropertyValueFactory<>("transactionId"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colDecidedBy.setCellValueFactory(new PropertyValueFactory<>("decidedBy"));

        if (!hasContent("Transaction.bin") || !hasContent("Budget.bin")) {
            emptyStateLabel.setText("Waiting on Treasurer module (Transaction.bin / Budget.bin are empty). " +
                    "Approvals can still be recorded manually.");
            emptyStateLabel.setStyle("-fx-text-fill: #8B6F00;");
            emptyStateLabel.setVisible(true);
        } else {
            emptyStateLabel.setVisible(false);
        }
        loadApprovals();
    }

    private boolean hasContent(String filename) {
        File f = new File(filename);
        return f.exists() && f.length() > 0;
    }

    private void loadApprovals() {
        approvalList.clear();
        File f = new File("ExpenditureApproval.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                approvalList.add((ExpenditureApproval) ois.readObject());
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        approvalTable.setItems(approvalList);
    }

    @FXML
    public void approveOnClick(ActionEvent actionEvent) {
        saveDecision("Approved");
    }

    @FXML
    public void rejectOnClick(ActionEvent actionEvent) {
        saveDecision("Rejected");
    }

    private void saveDecision(String status) {
        String approvalId = approvalIdField.getText().trim();
        String txnId = transactionIdField.getText().trim();
        String desc = descriptionField.getText().trim();
        String amtText = amountField.getText().trim();
        String decidedBy = decidedByField.getText().trim();

        if (approvalId.isEmpty() || txnId.isEmpty()) {
            statusLabel.setText("Approval ID and Transaction ID are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        double amount = 0;
        try { if (!amtText.isEmpty()) amount = Double.parseDouble(amtText); } catch (Exception ignored) {}

        ExpenditureApproval ea = new ExpenditureApproval(approvalId, txnId, desc, amount, status,
                decidedBy, java.time.LocalDate.now().toString());
        File f = new File("ExpenditureApproval.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos = (f.exists() && f.length() > 0)
                    ? new AppendableObjectOutputStream(fos)
                    : new ObjectOutputStream(fos);
            oos.writeObject(ea);
            oos.close();

            approvalIdField.clear();
            transactionIdField.clear();
            descriptionField.clear();
            amountField.clear();
            decidedByField.clear();
            loadApprovals();

            statusLabel.setText("Decision recorded: " + status);
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error saving decision");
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