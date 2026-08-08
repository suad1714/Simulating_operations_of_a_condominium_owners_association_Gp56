package com.example.simulating_operations_of_a_condominium_owners_association_gp56;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> userTypeComboBox;
    @javafx.fxml.FXML
    private Button clearButton;
    @javafx.fxml.FXML
    private PasswordField passwordPasswordField;
    @javafx.fxml.FXML
    private Button loginButton;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private TextField IDTextField;

    @javafx.fxml.FXML
    public void initialize() {
        userTypeComboBox.getItems().addAll(
                "Maintenance Officer",
                "Receptionist",
                "President",
                "Treasurer",
                "Secretary",
                "Resident",
                "Property Manager",
                "Security Supervisor",
                "System Administrator",
                "Inventory Manager"
        );
    }

    @javafx.fxml.FXML
    public void loginButtonOnAction(ActionEvent actionEvent) throws IOException {
        String id = IDTextField.getText().trim();
        String password = passwordPasswordField.getText().trim();
        String userType = userTypeComboBox.getValue();

        if (id.isEmpty() || password.isEmpty() || userType == null) {
            System.out.println("Please enter User ID, Password and select User Type.");
            return;
        }

        if (id.equals("admin") && password.equals("1234")) {

            System.out.println("Login Successful!");

            FXMLLoader loader = null;

            if (userType.equals("Maintenance Officer")) {

                loader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_condominium_owners_association_gp56/MaintenanceOfficerDashboard.fxml"));

            } else if (userType.equals("Receptionist")) {

                loader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_condominium_owners_association_gp56/ReceptionistDashboard.fxml"));

            } else if (userType.equals("President")) {

                loader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_condominium_owners_association_gp56/PresidentDashboard.fxml"));

            } else if (userType.equals("Treasurer")) {

                loader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_condominium_owners_association_gp56/TreasurerDashboard.fxml"));

            } else if (userType.equals("Secretary")) {

                loader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_condominium_owners_association_gp56/SecretaryDashboard.fxml"));

            } else if (userType.equals("Resident")) {

                loader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_condominium_owners_association_gp56/ResidentDashboard.fxml"));

            } else if (userType.equals("Property Manager")) {

                loader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_condominium_owners_association_gp56/PropertyManagerDashboard.fxml"));

            } else if (userType.equals("Security Supervisor")) {

                loader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_condominium_owners_association_gp56/SecuritySupervisorDashboard.fxml"));

            } else if (userType.equals("System Administrator")) {

                loader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_condominium_owners_association_gp56/WaezFXML/AdminDashboard.fxml"));

            } else if (userType.equals("Inventory Manager")) {

                loader = new FXMLLoader(getClass().getResource("/com/example/simulating_operations_of_a_condominium_owners_association_gp56/WaezFXML/InventoryDashboard.fxml"));

            }

            if (loader != null) {

                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

                stage.setScene(scene);
                stage.show();
            }

        } else {

            System.out.println("Invalid User ID or Password.");

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Login Failed");
            alert.setHeaderText(null);
            alert.setContentText("Invalid User ID or Password.");
            alert.showAndWait();

        }
    }

    @javafx.fxml.FXML
    public void clearButtonOnAction(ActionEvent actionEvent) {
        IDTextField.clear();
        passwordPasswordField.clear();
        userTypeComboBox.getSelectionModel().clearSelection();
        System.out.println("Fields Cleared");
    }
}