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

public class ViewUserAccountsController
{
    @javafx.fxml.FXML
    private Button searchButton;
    @javafx.fxml.FXML
    private TableView<User> userTableView;
    @javafx.fxml.FXML
    private Button logoutButton;
    @javafx.fxml.FXML
    private Button showAllButton;
    @javafx.fxml.FXML
    private TableColumn<User,String> usernameColumn;
    @javafx.fxml.FXML
    private TableColumn<User,Integer> userIdColumn;
    @javafx.fxml.FXML
    private TableColumn<User,String> roleColumn;
    @javafx.fxml.FXML
    private TextField userIdTextField;
    @javafx.fxml.FXML
    private Button refreshButton;
    @javafx.fxml.FXML
    private TableColumn<User,String> statusColumn;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private TableColumn<User,String> nameColumn;

    ObservableList<User> list = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        userIdColumn.setCellValueFactory(new PropertyValueFactory<>("userId"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadUsers();

    }
    private void loadUsers(){
        list.clear();
        File f = new File("User.bin");
        if(!f.exists()){
            return;
        }
        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while (true) {
                User u = (User)ois.readObject();
                list.add(u);
            }
        } catch (EOFException e) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        userTableView.setItems(list);

    }

    @javafx.fxml.FXML
    public void refreshButtonOnClick(ActionEvent actionEvent) {
        loadUsers();
    }

    @javafx.fxml.FXML
    public void backButtonOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("AdminDashboard.fxml"));
        Scene scene = new Scene(loader.load());

        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void showAllButtonOnClick(ActionEvent actionEvent) {
        ObservableList<User> list = FXCollections.observableArrayList();
        File f = new File("User.bin");
        if(!f.exists()){
            return;
        }
        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while(true){

                User u = (User) ois.readObject();
                list.add(u);
        }

    }
        catch (EOFException e){}
        catch (Exception e){
        e.printStackTrace();}
        userTableView.setItems(list);
    }

    @javafx.fxml.FXML
    public void logoutButtonOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("AdminLogin.fxml"));
        Scene scene = new Scene(loader.load());

        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void searchButtonOnClick(ActionEvent actionEvent) {
        ObservableList<User> list = FXCollections.observableArrayList();

        File f = new File("User.bin");

        if(!f.exists()){
            return;
        }

        try{

            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while(true){

                User u = (User) ois.readObject();

                if(u.getUserId() == Integer.parseInt(userIdTextField.getText())){

                    list.add(u);

                }

            }

        }
        catch(EOFException e){

        }
        catch(Exception e){

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("User Not Found.");
            a.show();

        }

        userTableView.setItems(list);
    }
}