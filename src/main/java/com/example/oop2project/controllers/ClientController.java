package com.example.oop2project.controllers;

import com.example.oop2project.HelloApplication;
import com.example.oop2project.model.Client;
import com.example.oop2project.model.Movie;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.text.Text;

import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;

import static com.example.oop2project.model.MovieList.aMovies;
import static com.example.oop2project.model.ScreeningList.aScreenings;

/**
 *controls the client movie screen
 * allows clients to view movies, screenings and lead to a buy screen
 * returns back to the login screen
 *
 * @author felix malboeuf
 */
public class ClientController {

    /**
     *store the movie currently selected
     */
    private Movie selectedMovie;

    /**
     * display the available movies
     */
    @FXML
    private ListView<Movie> MovieListView;

    /**
     * display available showtimes
     */
    @FXML
    private ListView ShowtimeListView;

    /**
     * discplay the clients id
     */
    @FXML
    private Text idText;

    /**
     * display the clients username
     */
    @FXML
    private Text usernameText;

    /**
     * stores the logged in client
     */
    private Client aClient;

    /**
     * initializes the client screen by showing movies and showtimes
     */
    @FXML
    protected void initialize() {
        setMovies();
        setShowtimes();
    }

    /**
     * checks if the movie is selected and opens the ticket purchase screen
     * display warning if nothing is selected
     * @param event the button click event
     * @throws IOException if the purchase view cannot be loaded
     */
    @FXML
    protected void onBuyButton(ActionEvent event) throws IOException {
        if (MovieListView.getSelectionModel().getSelectedItem() == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning!");
            alert.setHeaderText("no movie selected");
            alert.setContentText("movie or showtime must be selected");
            alert.showAndWait();
        } else {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("purchase-tickets-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 400, 400);
//        buyTicketsController newBuyTicketsController = fxmlLoader.getController();
//        newBuyTicketsController.getMovie(selectMovie());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("sign up");
            stage.setScene(scene);
            stage.show();
        }
    }

    /**
     * gets the movie selected in the movie list
     *
     * @return the selected movie
     */
    private Movie selectMovie() {
        selectedMovie = MovieListView.getSelectionModel().getSelectedItem();
        return selectedMovie;
    }

    /**
     * returns the user to the login screen
     *
     * @param event the button click event
     * @throws IOException if the login view cannot be loaded
     */
    @FXML
    protected void onBackButton(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 400);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("log in");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * sets the current client and updates the displayed client information
     * @param pClient the client to display
     */
    public void setClient(Client pClient) {
        this.aClient = pClient;
        idText.setText("ID: " + String.valueOf(aClient.getClientId()));
        usernameText.setText("Username: " + aClient.getName());


    }

    /**
     * adds the availble movies to the movie list
     */
    private void setMovies() {
        this.MovieListView.setItems(aMovies);
    }

    /**
     * adds the availble showtimes to the showtime list
     */
    private void setShowtimes() {
        // have to wait for showtime to be finished
        this.ShowtimeListView.setItems(aScreenings);
    }


}
