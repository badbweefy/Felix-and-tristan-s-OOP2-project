package com.example.oop2project.controllers;

import com.example.oop2project.model.Screening;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import static com.example.oop2project.model.MovieList.aMovies;
import static com.example.oop2project.model.ScreeningList.aScreenings;

import java.io.IOException;

public class ManagerController {
    private Screening aSelectedScreening;

    @FXML
    private Button moviesButton;

    @FXML
    private Button roomsButton;

    @FXML
    private Button addScreeningButton;

    @FXML
    private Button editScreeningsButton;

    @FXML
    private Button deleteScreeningButton;

    @FXML
    private Button backButton;

    @FXML
    private ListView<Screening> screeningsList;

    @FXML
    private void initialize() {
        this.screeningsList.setItems(aScreenings);
    }

    @FXML
    private void handleMoviesBtn() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("movie-edit-view.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) moviesButton.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    private void handleRoomsBtn() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("room-edit-view.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) roomsButton.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    private void handleAddScrBtn() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("add-screening-view.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) addScreeningButton.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    private void handleEditScrBtn() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("edit-screening-view.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) editScreeningsButton.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    private void handleDeleteScrBtn() {
        aSelectedScreening = screeningsList.getSelectionModel().getSelectedItem();

        if (aSelectedScreening == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Screening Selected");
            alert.setContentText("Please select a Screening to delete.");
            alert.showAndWait();
            return;
        }

        aScreenings.remove(aSelectedScreening);
        aSelectedScreening = null;
    }

    @FXML
    private void handleBackBtn() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Login-view.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) addScreeningButton.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

}
