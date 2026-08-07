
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

public class MeetingController {

    @FXML private TextField meetingIdField;
    @FXML private TextField titleField;
    @FXML private TextField dateField;
    @FXML private TextField timeField;
    @FXML private TextField locationField;
    @FXML private TextArea agendaArea;
    @FXML private Label statusLabel;
    @FXML private TableView<Meeting> meetingTable;
    @FXML private TableColumn<Meeting, String> colMeetingId;
    @FXML private TableColumn<Meeting, String> colTitle;
    @FXML private TableColumn<Meeting, String> colDate;
    @FXML private TableColumn<Meeting, String> colTime;
    @FXML private TableColumn<Meeting, String> colLocation;

    private ObservableList<Meeting> meetingList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colMeetingId.setCellValueFactory(new PropertyValueFactory<>("meetingId"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("time"));
        colLocation.setCellValueFactory(new PropertyValueFactory<>("location"));
        loadMeetings();
    }

    private void loadMeetings() {
        meetingList.clear();
        File f = new File("Meeting.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                Meeting m = (Meeting) ois.readObject();
                meetingList.add(m);
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        meetingTable.setItems(meetingList);
    }

    @FXML
    public void saveMeetingOnClick(ActionEvent actionEvent) {
        String id = meetingIdField.getText().trim();
        String title = titleField.getText().trim();
        String date = dateField.getText().trim();
        String time = timeField.getText().trim();
        String location = locationField.getText().trim();
        String agenda = agendaArea.getText().trim();

        if (id.isEmpty() || title.isEmpty() || date.isEmpty()) {
            statusLabel.setText("Meeting ID, Title, and Date are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        Meeting m = new Meeting(id, title, date, time, location, agenda);
        File f = new File("Meeting.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos = (f.exists() && f.length() > 0)
                    ? new AppendableObjectOutputStream(fos)
                    : new ObjectOutputStream(fos);
            oos.writeObject(m);
            oos.close();

            meetingIdField.clear();
            titleField.clear();
            dateField.clear();
            timeField.clear();
            locationField.clear();
            agendaArea.clear();
            loadMeetings();

            statusLabel.setText("Meeting scheduled successfully");
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error saving meeting");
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