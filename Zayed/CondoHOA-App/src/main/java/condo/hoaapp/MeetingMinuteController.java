
package condo.hoaapp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class MeetingMinuteController {

    @FXML private TextField minuteIdField;
    @FXML private TextField meetingIdField;
    @FXML private TextField dateField;
    @FXML private TextField attendeesField;
    @FXML private TextArea decisionsArea;
    @FXML private TextArea actionItemsArea;
    @FXML private Label statusLabel;
    @FXML private TableView<MeetingMinute> minuteTable;
    @FXML private TableColumn<MeetingMinute, String> colMinuteId;
    @FXML private TableColumn<MeetingMinute, String> colMeetingId;
    @FXML private TableColumn<MeetingMinute, String> colDate;
    @FXML private TableColumn<MeetingMinute, String> colAttendees;

    private ObservableList<MeetingMinute> minuteList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colMinuteId.setCellValueFactory(new PropertyValueFactory<>("minuteId"));
        colMeetingId.setCellValueFactory(new PropertyValueFactory<>("meetingId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colAttendees.setCellValueFactory(new PropertyValueFactory<>("attendees"));
        loadMinutes();
    }

    private void loadMinutes() {
        minuteList.clear();
        File f = new File("MeetingMinute.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                minuteList.add((MeetingMinute) ois.readObject());
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        minuteTable.setItems(minuteList);
    }

    @FXML
    public void saveMinuteOnClick(ActionEvent actionEvent) {
        String minuteId = minuteIdField.getText().trim();
        String meetingId = meetingIdField.getText().trim();
        String date = dateField.getText().trim();
        String attendees = attendeesField.getText().trim();
        String decisions = decisionsArea.getText().trim();
        String actionItems = actionItemsArea.getText().trim();

        if (minuteId.isEmpty() || meetingId.isEmpty()) {
            statusLabel.setText("Minute ID and Meeting ID are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        MeetingMinute mm = new MeetingMinute(minuteId, meetingId, date, attendees, decisions, actionItems);
        File f = new File("MeetingMinute.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos = (f.exists() && f.length() > 0)
                    ? new AppendableObjectOutputStream(fos)
                    : new ObjectOutputStream(fos);
            oos.writeObject(mm);
            oos.close();

            minuteIdField.clear();
            meetingIdField.clear();
            dateField.clear();
            attendeesField.clear();
            decisionsArea.clear();
            actionItemsArea.clear();
            loadMinutes();

            statusLabel.setText("Minutes saved");
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error saving minutes");
            statusLabel.setStyle("-fx-text-fill: red");
            e.printStackTrace();
        }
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