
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

public class NoticeController {

    @FXML private TextField noticeIdField;
    @FXML private TextField titleField;
    @FXML private TextField publishDateField;
    @FXML private TextField audienceField;
    @FXML private TextArea bodyArea;
    @FXML private Label statusLabel;
    @FXML private TableView<Notice> noticeTable;
    @FXML private TableColumn<Notice, String> colNoticeId;
    @FXML private TableColumn<Notice, String> colTitle;
    @FXML private TableColumn<Notice, String> colDate;
    @FXML private TableColumn<Notice, String> colAudience;

    private ObservableList<Notice> noticeList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNoticeId.setCellValueFactory(new PropertyValueFactory<>("noticeId"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("publishDate"));
        colAudience.setCellValueFactory(new PropertyValueFactory<>("audience"));
        loadNotices();
    }

    private void loadNotices() {
        noticeList.clear();
        File f = new File("Notice.bin");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                noticeList.add((Notice) ois.readObject());
            }
        } catch (EOFException eof) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        noticeTable.setItems(noticeList);
    }

    @FXML
    public void saveNoticeOnClick(ActionEvent actionEvent) {
        String id = noticeIdField.getText().trim();
        String title = titleField.getText().trim();
        String body = bodyArea.getText().trim();
        String date = publishDateField.getText().trim();
        String audience = audienceField.getText().trim();

        if (id.isEmpty() || title.isEmpty()) {
            statusLabel.setText("Notice ID and Title are required");
            statusLabel.setStyle("-fx-text-fill: red");
            return;
        }

        Notice n = new Notice(id, title, body, date, audience);
        File f = new File("Notice.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos = (f.exists() && f.length() > 0)
                    ? new AppendableObjectOutputStream(fos)
                    : new ObjectOutputStream(fos);
            oos.writeObject(n);
            oos.close();

            noticeIdField.clear();
            titleField.clear();
            bodyArea.clear();
            publishDateField.clear();
            audienceField.clear();
            loadNotices();

            statusLabel.setText("Notice published");
            statusLabel.setStyle("-fx-text-fill: green");
        } catch (Exception e) {
            statusLabel.setText("Error publishing notice");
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