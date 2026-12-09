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

/**
 * Controller responsible for managing the manager interface.
 * Allows managers to navigate between movie, room, and screening
 * management views, as well as delete existing screenings.
 *
 * @author Felix Leblanc Roy
 */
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

    /**
     * Initializes the controller by populating the screenings ListView
     * with the observable list of screenings.
     */
    @FXML
    private void initialize() {
        this.screeningsList.setItems(aScreenings);
    }

    /**
     * Opens the movie management view.
     *
     * @throws IOException if the movie management FXML file cannot be loaded
     */
    @FXML
    private void handleMoviesBtn() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("movie-edit-view.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) moviesButton.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    /**
     * Opens the screening room management view.
     *
     * @throws IOException if the room management FXML file cannot be loaded
     */
    @FXML
    private void handleRoomsBtn() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("room-edit-view.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) roomsButton.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    /**
     * Opens the view used to add a new screening.
     *
     * @throws IOException if the add-screening FXML file cannot be loaded
     */
    @FXML
    private void handleAddScrBtn() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("add-screening-view.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) addScreeningButton.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    /**
     * Opens the view used to edit existing screenings.
     *
     * @throws IOException if the edit-screening FXML file cannot be loaded
     */
    @FXML
    private void handleEditScrBtn() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("edit-screening-view.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) editScreeningsButton.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    /**
     * Deletes the currently selected screening from the observable list.
     * Displays a warning if no screening has been selected.
     */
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

    /**
     * Returns to the login view.
     *
     * @throws IOException if the login FXML file cannot be loaded
     */
    @FXML
    private void handleBackBtn() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Login-view.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) addScreeningButton.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

}
