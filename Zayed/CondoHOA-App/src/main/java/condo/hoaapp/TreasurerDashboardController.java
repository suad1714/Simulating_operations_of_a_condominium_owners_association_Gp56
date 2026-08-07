
package condo.hoaapp;

import javafx.event.ActionEvent;

import javafx.fxml.FXML;

import javafx.fxml.FXMLLoader;

import javafx.scene.Node;

import javafx.scene.Scene;

import javafx.stage.Stage;


public class TreasurerDashboardController {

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
    public void transactionsButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "TransactionView.fxml", "Condo HOA - Transactions");
    }

    @FXML
    public void budgetButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "BudgetView.fxml", "Condo HOA - Annual Budget");
    }

    @FXML
    public void invoicesButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "InvoiceView.fxml", "Condo HOA - Owner Dues Invoices");
    }

    @FXML
    public void paymentStatusButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "PaymentStatusView.fxml", "Condo HOA - Payment Status");
    }

    @FXML
    public void reconciliationButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "BankReconciliationView.fxml", "Condo HOA - Bank Reconciliation");
    }

    @FXML
    public void reserveFundButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "ReserveFundView.fxml", "Condo HOA - Reserve Fund");
    }

    @FXML
    public void financialReportButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "FinancialReportView.fxml", "Condo HOA - Financial Report");
    }

    @FXML
    public void auditLogButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "AuditLogView.fxml", "Condo HOA - Audit Log");
    }

    @FXML
    public void logoutButtonOnClick(ActionEvent actionEvent) {
        switchScene(actionEvent, "LoginView.fxml", "Condo HOA System - Login");
    }
}