package com.example.simulating_operations_of_a_condominium_owners_association_gp56.suad;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;

public class InventoryReportController
{
    @javafx.fxml.FXML
    private TableColumn<InventoryItem,String>  itemNameColumn;
    @javafx.fxml.FXML
    private Button exportButton;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem,Integer>  quantityColumn;
    @javafx.fxml.FXML
    private Button generateButton;
    @javafx.fxml.FXML
    private TableView<InventoryItem> reportTableView;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem,String>  statusColumn;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem,Integer>  itemIdColumn;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private ComboBox<String> reportTypeComboBox;
    @javafx.fxml.FXML
    private Button logoutButton;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem,String>  categoryColumn;
    @javafx.fxml.FXML
    private TextField reportPeriodTextField;

    ObservableList<InventoryItem> list = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        reportTypeComboBox.getItems().addAll("All Items","Available","Out of Stock");
        itemIdColumn.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        itemNameColumn.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    @javafx.fxml.FXML
    public void exportButtonOnClick(ActionEvent actionEvent) {

        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Report Exported Successfully.");
        a.show();

    }

    @javafx.fxml.FXML
    public void generateButtonOnClick(ActionEvent actionEvent) {
        list.clear();

        File f = new File("Inventory.bin");

        if(!f.exists()){
            return;
        }

        try{

            ObjectInputStream ois =
                    new ObjectInputStream(new FileInputStream(f));

            while(true){

                InventoryItem item = (InventoryItem) ois.readObject();

                if(reportTypeComboBox.getValue().equals("All Items")){

                    list.add(item);

                }

                else if(reportTypeComboBox.getValue().equals(item.getStatus())){

                    list.add(item);

                }

            }

        }

        catch(EOFException e){

        }

        catch(Exception e){

            e.printStackTrace();

        }

        reportTableView.setItems(list);

    }

    @javafx.fxml.FXML
    public void backButtonOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("InventoryDashboard.fxml"));

        Scene scene = new Scene(loader.load());

        Stage stage =
                (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void logoutButtonOnClick(ActionEvent actionEvent) throws  IOException {

        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("LoginView.fxml"));

        Scene scene = new Scene(loader.load());

        Stage stage =
                (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
}