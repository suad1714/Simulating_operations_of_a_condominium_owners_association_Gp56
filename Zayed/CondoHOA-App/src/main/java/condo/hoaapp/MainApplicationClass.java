package condo.hoaapp;

import javafx.application.Application;

import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;

import javafx.stage.Stage;

import java.io.IOException;

public class  MainApplicationClass extends Application {

    @Override
    public void start(Stage defaultStage) throws IOException {

        FXMLLoader myFxmlLoader = new FXMLLoader(
                MainApplicationClass.class.getResource("LoginView.fxml")
        );

        Scene firstScene = new Scene(myFxmlLoader.load());

        defaultStage.setTitle("Condo HOA System - Login");

        defaultStage.setScene(firstScene);
        defaultStage.show();
        defaultStage.setResizable(false);
    }

    public static void main(String[] args) {
        launch(args);
    }
}