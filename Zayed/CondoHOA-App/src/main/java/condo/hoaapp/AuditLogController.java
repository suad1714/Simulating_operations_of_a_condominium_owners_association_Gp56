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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AuditLogController {

    @FXML private TextField logIdField;
    @FXML private TextField userField;
    @FXML private TextField actionField;
    @FXML private TextField targetModuleField;
    @FXML private TextField detailsField;
    @FXML private Label statusLabel;
    @FXML private TableView<AuditLog> auditTable;
    @FXML private TableColumn<AuditLog, String> colLogId;
    @FXML private TableColumn<AuditLog, String> colTimestamp;
    @FXML private TableColumn<AuditLog, String> colUser;
    @FXML private TableColumn<AuditLog, String> colAction;
    @FXML private TableColumn<AuditLog, String> colTargetModule;
    @FXML private TableColumn<AuditLog, String> colDetails;

    private ObservableList<AuditLog> auditList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colLogId.setCellValueFactory(new PropertyValueFactory<>("logId"));
        colTimestamp.setCellValueFactory(new PropertyValueFactory<>("timestamp"));
        colUser.setCellValueFactory(new PropertyValueFactory<>("user"));
        colAction.setCellValueFactory(new PropertyValueFactory<>("action"));
        colTargetModule.setCellValueFactory(new PropertyValueFactory<>("targetModule"));
        colDetails.setCellValueFactory(new PropertyValueFactory<>("details"));
        loadAuditLog();
    }

    private void loadAuditLog() {
        auditList.clear();
        File f = new File("AuditLog.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                auditList.add((AuditLog) ois.readObject());
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        auditTable.setItems(auditList);
    }

    @FXML
    public void saveAuditOnClick(ActionEvent actionEvent) {
        String id = logIdField.getText().trim();
        String user = userField.getText().trim();
        String action = actionField.getText().trim();
        String module = targetModuleField.getText().trim();
        String details = detailsField.getText().trim();

        if (id.isEmpty() || action.isEmpty()) {
            statusLabel.setText("Log ID and Action are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        AuditLog log = new AuditLog(id, timestamp, user, action, module, details);
        File f = new File("AuditLog.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos = (f.exists() && f.length() > 0)
                    ? new AppendableObjectOutputStream(fos)
                    : new ObjectOutputStream(fos);
            oos.writeObject(log);
            oos.close();

            logIdField.clear();
            userField.clear();
            actionField.clear();
            targetModuleField.clear();
            detailsField.clear();
            loadAuditLog();

            statusLabel.setText("Audit entry saved");
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error saving audit entry");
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