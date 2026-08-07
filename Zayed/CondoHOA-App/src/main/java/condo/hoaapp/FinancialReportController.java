
package condo.hoaapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class FinancialReportController {

    @FXML private Label periodLabel;
    @FXML private Label totalIncomeLabel;
    @FXML private Label totalExpenseLabel;
    @FXML private Label netBalanceLabel;
    @FXML private Label transactionCountLabel;
    @FXML private Label invoiceCountLabel;
    @FXML private Label budgetCountLabel;
    @FXML private Label reserveCountLabel;

    @FXML
    public void initialize() {
        periodLabel.setText("Period: " + java.time.Year.now().toString());
        transactionCountLabel.setText("Transactions recorded: " + countRecords("Transaction.bin"));
        invoiceCountLabel.setText("Invoices issued: " + countRecords("Invoice.bin"));
        budgetCountLabel.setText("Budget lines: " + countRecords("Budget.bin"));
        reserveCountLabel.setText("Reserve entries: " + countRecords("ReserveFund.bin"));

        double income = sumTransactions("Income");
        double expense = sumTransactions("Expense");
        totalIncomeLabel.setText(String.format("Total Income: $%.2f", income));
        totalExpenseLabel.setText(String.format("Total Expense: $%.2f", expense));
        netBalanceLabel.setText(String.format("Net Balance: $%.2f", income - expense));
    }

    private int countRecords(String filename) {
        File f = new File(filename);
        if (!f.exists()) return 0;
        int count = 0;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                ois.readObject();
                count++;
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    private double sumTransactions(String typeMatch) {
        File f = new File("Transaction.bin");
        if (!f.exists()) return 0.0;
        double total = 0.0;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                Transaction t = (Transaction) ois.readObject();
                if (t.getType() != null && t.getType().equalsIgnoreCase(typeMatch)) {
                    try {
                        total += Double.parseDouble(t.getAmount());
                    } catch (NumberFormatException nfe) {
                    }
                }
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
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