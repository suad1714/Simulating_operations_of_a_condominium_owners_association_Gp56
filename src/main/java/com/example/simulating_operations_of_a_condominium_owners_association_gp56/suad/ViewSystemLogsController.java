package com.example.simulating_operations_of_a_condominium_owners_association_gp56.suad;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;

public class ViewSystemLogsController
{
    @javafx.fxml.FXML
    private TableView<SystemLog> systemLogTableView;
    @javafx.fxml.FXML
    private TableColumn<SystemLog,String> logIdColumn;
    @javafx.fxml.FXML
    private Button clearButton;
    @javafx.fxml.FXML
    private Button refreshButton;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private ComboBox<String> logCategoryComboBox;
    @javafx.fxml.FXML
    private Button loadLogsButton;
    @javafx.fxml.FXML
    private TableColumn<SystemLog,String> dateColumn;
    @javafx.fxml.FXML
    private Button logoutButton;
    @javafx.fxml.FXML
    private TableColumn<SystemLog,String> userColumn;
    @javafx.fxml.FXML
    private TableColumn<SystemLog,String> activityColumn;

    ObservableList<SystemLog> list = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        logCategoryComboBox.getItems().addAll("All Logs","Login","User","Inventory");

        logIdColumn.setCellValueFactory(new PropertyValueFactory<>("logId"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        userColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        activityColumn.setCellValueFactory(new PropertyValueFactory<>("activity"));
    }
    private void loadLogs(){
        list.clear();

        File f = new File("SystemLog.bin");

        if(!f.exists()){
            return;
        }

        try{

            ObjectInputStream ois =
                    new ObjectInputStream(new FileInputStream(f));

            while(true){

                SystemLog log = (SystemLog) ois.readObject();

                list.add(log);

            }

        }

        catch(EOFException e){

        }

        catch(Exception e){

            e.printStackTrace();

        }

        systemLogTableView.setItems(list);
    }

    @javafx.fxml.FXML
    public void clearButtonOnClick(ActionEvent actionEvent) {
        list.clear();

        systemLogTableView.setItems(list);

        logCategoryComboBox.setValue(null);
    }

    @javafx.fxml.FXML
    public void refreshButtonOnClick(ActionEvent actionEvent) {
        loadLogs();
    }

    @javafx.fxml.FXML
    public void loadLogsButtonOnClick(ActionEvent actionEvent) {
        loadLogs();
    }

    @javafx.fxml.FXML
    public void backButtonOnClick(ActionEvent actionEvent)throws IOException {
        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("AdminDashboard.fxml"));

        Scene scene = new Scene(loader.load());

        Stage stage =
                (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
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