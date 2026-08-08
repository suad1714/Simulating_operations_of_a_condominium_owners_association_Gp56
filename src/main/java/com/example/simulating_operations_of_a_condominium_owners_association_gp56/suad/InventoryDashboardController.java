package com.example.simulating_operations_of_a_condominium_owners_association_gp56.suad;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class InventoryDashboardController
{
    @javafx.fxml.FXML
    private Button removeItemButton;
    @javafx.fxml.FXML
    private Button inventoryReportButton;
    @javafx.fxml.FXML
    private Button viewInventoryButton;
    @javafx.fxml.FXML
    private Button updateStockButton;
    @javafx.fxml.FXML
    private Button logoutButton;
    @javafx.fxml.FXML
    private Button addItemButton;
    @javafx.fxml.FXML
    private Button searchInventoryButton;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void addItemButtonOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("AddInventoryItem.fxml"));
        Scene scene = new Scene(loader.load());

        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void updateStockButtonOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("UpdateStock.fxml"));
        Scene scene = new Scene(loader.load());

        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void inventoryReportButtonOnClick(ActionEvent actionEvent) throws IOException {   FXMLLoader loader = new FXMLLoader(getClass().getResource("InventoryReport.fxml"));
        Scene scene = new Scene(loader.load());

        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void removeItemButtonOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("RemoveInventoryItem.fxml"));
        Scene scene = new Scene(loader.load());

        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void viewInventoryButtonOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ViewInventory.fxml"));
        Scene scene = new Scene(loader.load());

        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void logoutButtonOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("LogmView.fxml"));
        Scene scene = new Scene(loader.load());

        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void searchInventoryButtonOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("SearchInventory.fxml"));
        Scene scene = new Scene(loader.load());

        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
}