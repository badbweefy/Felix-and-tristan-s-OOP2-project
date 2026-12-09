package com.example.oop2project.controllers;


import com.example.oop2project.model.Movie;
import com.example.oop2project.model.Screening;
import com.example.oop2project.model.ScreeningRoom;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * @link ManagerViewController
 */

public class AddScreeningController {
    // change it to the actual link i used this as a placeholder
    private static final String MANAGER_VIEW = "/com/example/oop2project/manager-view.fxml";

    /**
     * @varible for date/time
     */
    @FXML private DatePicker datePicker;
    /**
     * @variable for a list to saves time data
     */
    @FXML private ListView<LocalTime> screeningTimesListView;
    /**
     * @variable for a list that saves movies data
     */
    @FXML private ListView<Movie> moviesListView;
    /**
     * @variable for a list that saves screenings data
     */
    @FXML private ListView<ScreeningRoom> roomsListView;
    @FXML private Button backButton;

    /**
     * fills the time move and room list
     */
    @FXML
    protected void initialize() {
        screeningTimesListView.setItems(moviesListView.getTimeSlots());
        ManagerController.fillMovieList(moviesListView);
        ManagerController.fillRoomList(roomsListView);
    }

    /**
     * input new screening data and saves new screening
     */
    @FXML
    private void onSave() {
        LocalDate date = datePicker.getValue();
        LocalTime time = screeningTimesListView.getSelectionModel().getSelectedItem();
        Movie movie = moviesListView.getSelectionModel().getSelectedItem();
        ScreeningRoom room = roomsListView.getSelectionModel().getSelectedItem();

        if (date == null || time == null || movie == null || room == null) ;
        {
            showError("select a date, a time, a movie or a room");
        }
        return;

        Screening screening = new Screening(nextID(), room.getRoomID(), movie.getMovieID());
        screening.setDataTime(LocalDateTime.of(date, time));
        ManagerController.getScreening().add(screening);
        onBack();
    }

    /**
     * give the back button function and shows an alert if error happens
     */
    @FXML
    private void onBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(MANAGER_VIEW));
            ((Stage) backButton.getScene().getWindow()).setScene(new Scene(loader.load()));
        } catch (Exception e) {
            showError("Could not load Manager view");
        }
    }


    /**
     *
     * @return returns a high id number and if id is null it returns one
     */
    private int nextID() {
        int max = 0;
        for (Screening screening : ManagerController.getScreenings()){
            if (screening.getScreeningId() > max) {
                max = screening.getScreeningId();
            }
        }
        return max + 1;
    }

    /**
     *
     * @param pmessage shows the text
     */
    private void showError(String pmessage) {
        Alert alert = new Alert(Alert.AlertType.ERROR, pmessage);
        alert.setHeaderText(null);
        alert.showAndWait();
    }

}
