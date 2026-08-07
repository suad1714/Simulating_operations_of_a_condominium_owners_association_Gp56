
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

public class ViolationController {

    @FXML private TextField violationIdField;
    @FXML private TextField unitNumberField;
    @FXML private TextField ownerNameField;
    @FXML private TextField ruleBrokenField;
    @FXML private TextField dateField;
    @FXML private TextField statusField;
    @FXML private TextField fineField;
    @FXML private Label statusLabel;
    @FXML private TableView<Violation> violationTable;
    @FXML private TableColumn<Violation, String> colViolationId;
    @FXML private TableColumn<Violation, String> colUnit;
    @FXML private TableColumn<Violation, String> colOwnerName;
    @FXML private TableColumn<Violation, String> colRule;
    @FXML private TableColumn<Violation, String> colDate;
    @FXML private TableColumn<Violation, String> colStatus;
    @FXML private TableColumn<Violation, String> colFine;

    private ObservableList<Violation> violationList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colViolationId.setCellValueFactory(new PropertyValueFactory<>("violationId"));
        colUnit.setCellValueFactory(new PropertyValueFactory<>("unitNumber"));
        colOwnerName.setCellValueFactory(new PropertyValueFactory<>("ownerName"));
        colRule.setCellValueFactory(new PropertyValueFactory<>("ruleBroken"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colFine.setCellValueFactory(new PropertyValueFactory<>("fine"));
        loadViolations();
    }

    private void loadViolations() {
        violationList.clear();
        File f = new File("Violation.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                violationList.add((Violation) ois.readObject());
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        violationTable.setItems(violationList);
    }

    @FXML
    public void saveViolationOnClick(ActionEvent actionEvent) {
        String id = violationIdField.getText().trim();
        String unit = unitNumberField.getText().trim();
        String owner = ownerNameField.getText().trim();
        String rule = ruleBrokenField.getText().trim();
        String date = dateField.getText().trim();
        String status = statusField.getText().trim();
        String fine = fineField.getText().trim();

        if (id.isEmpty() || rule.isEmpty()) {
            statusLabel.setText("Violation ID and Rule are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        Violation v = new Violation(id, unit, owner, rule, date, status, fine);
        File f = new File("Violation.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos = (f.exists() && f.length() > 0)
                    ? new AppendableObjectOutputStream(fos)
                    : new ObjectOutputStream(fos);
            oos.writeObject(v);
            oos.close();

            violationIdField.clear();
            unitNumberField.clear();
            ownerNameField.clear();
            ruleBrokenField.clear();
            dateField.clear();
            statusField.clear();
            fineField.clear();
            loadViolations();

            statusLabel.setText("Violation saved");
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error saving violation");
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