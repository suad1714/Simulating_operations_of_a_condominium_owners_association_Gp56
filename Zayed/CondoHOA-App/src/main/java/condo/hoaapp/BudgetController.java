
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

public class BudgetController {

    @FXML private TextField categoryField;
    @FXML private TextField allocatedField;
    @FXML private TextField spentField;
    @FXML private TextField remainingField;
    @FXML private TextField fiscalYearField;
    @FXML private Label statusLabel;
    @FXML private TableView<Budget> budgetTable;
    @FXML private TableColumn<Budget, String> colCategory;
    @FXML private TableColumn<Budget, String> colAllocated;
    @FXML private TableColumn<Budget, String> colSpent;
    @FXML private TableColumn<Budget, String> colRemaining;
    @FXML private TableColumn<Budget, String> colFiscalYear;

    private ObservableList<Budget> budgetList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colAllocated.setCellValueFactory(new PropertyValueFactory<>("allocated"));
        colSpent.setCellValueFactory(new PropertyValueFactory<>("spent"));
        colRemaining.setCellValueFactory(new PropertyValueFactory<>("remaining"));
        colFiscalYear.setCellValueFactory(new PropertyValueFactory<>("fiscalYear"));
        loadBudget();
    }

    private void loadBudget() {
        budgetList.clear();
        File f = new File("Budget.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                budgetList.add((Budget) ois.readObject());
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        budgetTable.setItems(budgetList);
    }

    @FXML
    public void saveBudgetOnClick(ActionEvent actionEvent) {
        String category = categoryField.getText().trim();
        String allocated = allocatedField.getText().trim();
        String spent = spentField.getText().trim();
        String remaining = remainingField.getText().trim();
        String year = fiscalYearField.getText().trim();

        if (category.isEmpty() || allocated.isEmpty()) {
            statusLabel.setText("Category and Allocated amount are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        Budget b = new Budget(category, allocated, spent, remaining, year);
        File f = new File("Budget.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos = (f.exists() && f.length() > 0)
                    ? new AppendableObjectOutputStream(fos)
                    : new ObjectOutputStream(fos);
            oos.writeObject(b);
            oos.close();

            categoryField.clear();
            allocatedField.clear();
            spentField.clear();
            remainingField.clear();
            fiscalYearField.clear();
            loadBudget();

            statusLabel.setText("Budget line saved");
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error saving budget");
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