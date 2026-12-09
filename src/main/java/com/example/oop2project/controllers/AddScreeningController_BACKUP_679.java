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

import static com.example.oop2project.controllers.RoomListController.ROOMS;
import static com.example.oop2project.model.MovieList.aMovies;
import static com.example.oop2project.model.ScreeningList.aScreening;

/**
 * @link ManagerViewController
 */

public class AddScreeningController {
<<<<<<< HEAD

    private static final String MANAGER_VIEW = "/com/example/oop2project/manager-rooms-view.fxml";
=======
    // change it to the actual link i used this as a placeholder
    private static final String MANAGER_VIEW = "/com/example/oop2project/manager-view.fxml";
>>>>>>> 5c2a9efbd776c24451ef762ea2d0f28572cba9ab

    /**
     * saves date/time
     */
    @FXML private DatePicker datePicker;
    /**
     *  a list to saves time data
     */
    @FXML private ListView<LocalTime> screeningTimesListView;
    /**
     *  a list that saves movies data
     */
    @FXML private ListView<Movie> moviesListView;
    /**
     *  a list that saves screenings data
     */
    @FXML private ListView<ScreeningRoom> roomsListView;
    @FXML private Button backButton;

    /**
     * fills the time move and room list
     */
    @FXML
    protected void initialize() {
<<<<<<< HEAD
        screeningTimesListView.setItems(FXCollections.observableArrayList(
                LocalTime.of(10, 0), LocalTime.of(13, 0), LocalTime.of(16, 0),
                LocalTime.of(19, 0), LocalTime.of(21, 30)));
        moviesListView.setItems(aMovies);
        roomsListView.setItems(ROOMS);

        moviesListView.setCellFactory(new Callback<ListView<Movie>, ListCell<Movie>>() {
            @Override
            public ListCell<Movie> call(ListView<Movie> pListView) {
                return new MovieCell();
            }
        });
        roomsListView.setCellFactory(new Callback<ListView<ScreeningRoom>, ListCell<ScreeningRoom>>() {
            @Override
            public ListCell<ScreeningRoom> call(ListView<ScreeningRoom> pListView) {
                return new RoomCell();
            }
        });
=======
        screeningTimesListView.setItems(moviesListView.getTimeSlots());
        ManagerController.fillMovieList(moviesListView);
        ManagerController.fillRoomList(roomsListView);
>>>>>>> 5c2a9efbd776c24451ef762ea2d0f28572cba9ab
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

        if (date == null || time == null || movie == null || room == null) {
            showError("select a date, a time, a movie or a room");
            return;
        }


        Screening screening = new Screening(nextID(), room.getRoomID(), movie.getMovieID());
<<<<<<< HEAD
        screening.setDateTime(LocalDateTime.of(date, time));
        aScreening.add(screening);
=======
        screening.setDataTime(LocalDateTime.of(date, time));
        ManagerController.getScreening().add(screening);
>>>>>>> 5c2a9efbd776c24451ef762ea2d0f28572cba9ab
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
<<<<<<< HEAD
        for (Screening screening : aScreening){
=======
        for (Screening screening : ManagerController.getScreenings()){
>>>>>>> 5c2a9efbd776c24451ef762ea2d0f28572cba9ab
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

    /**
     * Displays a movie in the list as its title and runtime.
     */
    private static class MovieCell extends ListCell<Movie> {
        @Override
        protected void updateItem(Movie pMovie, boolean pEmpty) {
            super.updateItem(pMovie, pEmpty);
            if (pEmpty || pMovie == null) {
                setText(null);
            } else {
                setText(pMovie.getTitle() + " (" + pMovie.getRuntime() + " min)");
            }
        }
    }

    /**
     * Displays a room in the list as its name and capacity.
     */
    private static class RoomCell extends ListCell<ScreeningRoom> {
        @Override
        protected void updateItem(ScreeningRoom pRoom, boolean pEmpty) {
            super.updateItem(pRoom, pEmpty);
            if (pEmpty || pRoom == null) {
                setText(null);
            } else {
                setText(pRoom.getRoomName() + " (" + pRoom.getCapacity() + " seats)");
            }
        }
    }

}
