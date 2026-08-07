
package condo.hoaapp;

import javafx.event.ActionEvent;

import javafx.fxml.FXML;

import javafx.fxml.FXMLLoader;

import javafx.scene.Node;

import javafx.scene.Scene;

import javafx.stage.Stage;


public class PresidentDashboardController {

    private void switchScene(ActionEvent actionEvent, String fxmlFile, String title) {
        try {

            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxmlFile));
            Scene nextScene = new Scene(fxmlLoader.load());

            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

            stage.setTitle(title);

            stage.setScene(nextScene);
            stage.show();
            stage.setResizable(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void ownersButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "OwnerView.fxml", "Condo HOA - Manage Owners");
    }

    @FXML
    public void meetingsButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "MeetingView.fxml", "Condo HOA - Board Meetings");
    }

    @FXML
    public void minutesButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "MeetingMinuteView.fxml", "Condo HOA - Meeting Minutes");
    }

    @FXML
    public void noticesButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "NoticeView.fxml", "Condo HOA - Notices & Announcements");
    }

    @FXML
    public void vendorsButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "VendorView.fxml", "Condo HOA - Vendors & Contracts");
    }

    @FXML
    public void expendituresButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "ExpenditureApprovalView.fxml", "Condo HOA - Approve Expenditures");
    }

    @FXML
    public void violationsButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "ViolationView.fxml", "Condo HOA - Rule Violations");
    }

    @FXML
    public void reportButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "AnnualReportView.fxml", "Condo HOA - Annual Activity Report");
    }

    @FXML
    public void logoutButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "LoginView.fxml", "Condo HOA System - Login");
    }
}