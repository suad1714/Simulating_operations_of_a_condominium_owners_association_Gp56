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

public class UpdateStockController
{
    @javafx.fxml.FXML
    private TableColumn<InventoryItem,String> itemNameColumn;
    @javafx.fxml.FXML
    private TextField itemNameTextField;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem,Integer> itemIdColumn;
    @javafx.fxml.FXML
    private Button loadButton;
    @javafx.fxml.FXML
    private TextField currentStockTextField;
    @javafx.fxml.FXML
    private Button logoutButton;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem,String> categoryColumn;
    @javafx.fxml.FXML
    private TextField itemIdTextField;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem,Integer> quantityColumn;
    @javafx.fxml.FXML
    private Button clearButton;
    @javafx.fxml.FXML
    private TextField newQuantityTextField;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private Button updateButton;
    @javafx.fxml.FXML
    private TableView<InventoryItem> inventoryTableView;

    ObservableList<InventoryItem> list = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        itemIdColumn.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        itemNameColumn.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
    }

    @javafx.fxml.FXML
    public void loadButtonOnClick(ActionEvent actionEvent) {
        File f = new File("Inventory.bin");

        if (!f.exists()) {
            return;
        }

        try {

            ObjectInputStream ois =
                    new ObjectInputStream(new FileInputStream(f));

            while (true) {

                InventoryItem item = (InventoryItem) ois.readObject();

                if (item.getItemId() == Integer.parseInt(itemIdTextField.getText())) {

                    itemNameTextField.setText(item.getItemName());
                    currentStockTextField.setText(String.valueOf(item.getQuantity()));

                    break;

                }

            }

            ois.close();

        } catch (EOFException e) {

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Item Not Found.");
            a.show();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    @javafx.fxml.FXML
    public void clearButtonOnClick(ActionEvent actionEvent) {
        itemIdTextField.clear();
        itemNameTextField.clear();
        currentStockTextField.clear();
        newQuantityTextField.clear();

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
    public void updateButtonOnClick(ActionEvent actionEvent) {
        File inputFile = new File("Inventory.bin");
        File tempFile = new File("Temp.bin");

        try{

            ObjectInputStream ois =
                    new ObjectInputStream(new FileInputStream(inputFile));

            ObjectOutputStream oos =
                    new ObjectOutputStream(new FileOutputStream(tempFile));

            while(true){

                InventoryItem item = (InventoryItem) ois.readObject();

                if(item.getItemId() == Integer.parseInt(itemIdTextField.getText())){

                    item.setQuantity(
                            Integer.parseInt(newQuantityTextField.getText())
                    );

                }

                oos.writeObject(item);

            }

        }

        catch(EOFException e){

        }

        catch(Exception e){

            e.printStackTrace();

        }

        inputFile.delete();
        tempFile.renameTo(inputFile);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Stock Updated Successfully.");
        alert.show();
    }

    @javafx.fxml.FXML
    public void logoutButtonOnClick(ActionEvent actionEvent) throws IOException {

        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("LoginView.fxml"));

        Scene scene = new Scene(loader.load());

        Stage stage =
                (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
}