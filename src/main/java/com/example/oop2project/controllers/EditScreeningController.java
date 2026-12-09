package com.example.oop2project.controllers;


import com.example.oop2project.model.Movie;
import com.example.oop2project.model.Screening;
import com.example.oop2project.model.ScreeningRoom;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;


public class EditScreeningController {
    // again a place holder you can change the link to what ever is needed
    private static final String MANAGER_VIEW = "/com/example/oop2project/manager-rooms-view.fxml"; // adjust if needed

    private Screening aScreening;

    /**
     * variable for date/time
     */
    @FXML private DatePicker datePicker;
    /**
     * variable saves list of times
     */
    @FXML private ListView<LocalTime> screeningTimesListView;
    /**
     * variable saves list of movies
     */
    @FXML private ListView<Movie> moviesListView;
    /**
     * variable list for screenings
     */
    @FXML private ListView<ScreeningRoom> roomsListView;
    /**
     * button to save stuff
     */
    @FXML private Button saveButton;
    /**
     * button to go back
     */
    @FXML private Button backButton;

    /**
     * loads data before the page fully loads
     */
    @FXML
    public void initialize() {
        screeningTimesListView.setItems(ManagerViewController.getTimeSlots());
        ManagerViewController.fillMovieList(moviesListView);
        ManagerViewController.fillRoomList(roomsListView);

        aScreening = ManagerViewController.getSelectedScreening();
        if (aScreening == null) {
            saveButton.setDisable(true);
            showError("No screening selected. Go back and pick one to edit.");
            return;
        }

        //  Pre-select the screening's current data
        if (aScreening.getDateTime() != null) {
            datePicker.setValue(aScreening.getDateTime().toLocalDate());
            screeningTimesListView.getSelectionModel().select(aScreening.getDateTime().toLocalTime());
        }
        moviesListView.getSelectionModel().select(ManagerViewController.findMovie(aScreening.getMovieId()));
        roomsListView.getSelectionModel().select(ManagerViewController.findRoom(aScreening.getRoomId()));
    }

    /**
     * saves the data edited
     */
    @FXML
    private void onSave() {
        LocalDate date = datePicker.getValue();
        LocalTime time = screeningTimesListView.getSelectionModel().getSelectedItem();
        Movie movie = moviesListView.getSelectionModel().getSelectedItem();
        ScreeningRoom room = roomsListView.getSelectionModel().getSelectedItem();

        if (date == null || time == null || movie == null || room == null) {
            showError("Select a date, a time, a movie and a room.");
            return;
        }

        //author notes save the data and updated view
        Screening updated = new Screening(aScreening.getScreeningId(), room.getRoomID(), movie.getMovieID());
        updated.setDateTime(LocalDateTime.of(date, time));
        int index = ManagerViewController.getScreenings().indexOf(aScreening);
        ManagerViewController.getScreenings().set(index, updated);
        onBack();
    }

    /**
     * function for the back button
     */
    @FXML
    private void onBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(MANAGER_VIEW));
            ((Stage) backButton.getScene().getWindow()).setScene(new Scene(loader.load()));
        } catch (Exception e) {
            showError("Could not open the Manager View.");
        }
    }

    /**
     *
     * @param message shows the error message
     */
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}


