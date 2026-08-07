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

public class AnnualReportController {

    @FXML private Label yearLabel;
    @FXML private Label meetingCountLabel;
    @FXML private Label noticeCountLabel;
    @FXML private Label violationCountLabel;
    @FXML private Label vendorCountLabel;
    @FXML private Label approvalCountLabel;
    @FXML private Label ownerCountLabel;

    @FXML
    public void initialize() {
        yearLabel.setText(java.time.Year.now().toString());
        meetingCountLabel.setText("Meetings held: " + countRecords("Meeting.bin"));
        noticeCountLabel.setText("Notices posted: " + countRecords("Notice.bin"));
        violationCountLabel.setText("Violations logged: " + countRecords("Violation.bin"));
        vendorCountLabel.setText("Vendors active: " + countRecords("Vendor.bin"));
        approvalCountLabel.setText("Expenditure approvals: " + countRecords("ExpenditureApproval.bin"));
        ownerCountLabel.setText("Registered owners: " + countRecords("Owner.bin"));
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

    @FXML
    public void backButtonOnClick(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("PresidentDashboardView.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Condo HOA - President Dashboard");
            stage.setScene(scene);
            stage.show();
            stage.setResizable(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}