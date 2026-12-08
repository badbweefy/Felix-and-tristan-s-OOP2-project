package com.example.oop2project.controllers;

import com.example.oop2project.model.*;
import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

import static com.example.oop2project.model.MovieList.aMovies;

public class MovieEditController {
    private Movie selectedMovie;

    @FXML
    private ListView<Movie> movieList;

    @FXML
    private Button editButton;

    @FXML
    private Button deleteButton;

    @FXML
    private Button addButton;

    @FXML
    private Button backButton;

    @FXML
    private TextField movieNameField;

    @FXML
    private TextField runtimeField;

    public void setMovies() {
        this.movieList.setItems(aMovies);
    }

    @FXML
    private void initialize() {
        setMovies();
    }

    @FXML
    private void handleAdd() {
        if(!this.movieNameField.getText().isBlank() && !this.runtimeField.getText().isBlank()) {
            try {
                String movieName = this.movieNameField.getText();
                int runtime = Integer.parseInt(runtimeField.getText());
                Movie newMovie = new Movie(runtime, movieName);
                aMovies.add(newMovie);

                movieList.refresh();

                movieNameField.clear();
                runtimeField.clear();

                editButton.setText("Edit");

            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid Runtime");
                alert.setContentText("Runtime must be a valid number.");
                alert.showAndWait();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Missing Information");
            alert.setContentText("Please enter a movie name and a runtime.");
            alert.showAndWait();
        }
    }

    @FXML
    private void handleEdit() {
        if(this.editButton.getText().equals("Edit")) {
            selectedMovie = movieList.getSelectionModel().getSelectedItem();

            if (selectedMovie == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("No Movie Selected");
                alert.setContentText("Please select a movie to edit.");
                alert.showAndWait();
                return;
            }

            movieNameField.setText(selectedMovie.getTitle());
            runtimeField.setText(String.valueOf(selectedMovie.getRuntime()));

            editButton.setText("Save");

        } else {
            if (movieNameField.getText().isBlank() || runtimeField.getText().isBlank()) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Missing Information");
                alert.setContentText("Please fill in both fields.");
                alert.showAndWait();
                return;
            }

            try {
                String movieName = movieNameField.getText();
                int runtime = Integer.parseInt(runtimeField.getText());

                selectedMovie.setTitle(movieName);
                selectedMovie.setRuntime(runtime);

                movieList.refresh();

                movieNameField.clear();
                runtimeField.clear();

                editButton.setText("Edit");
                selectedMovie = null;

            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid Runtime");
                alert.setContentText("Runtime must be a valid number.");
                alert.showAndWait();
            }
        }
    }

    @FXML
    private void handleDelete() {
        selectedMovie = movieList.getSelectionModel().getSelectedItem();

        if (selectedMovie == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Movie Selected");
            alert.setContentText("Please select a movie to delete.");
            alert.showAndWait();
            return;
        }

        aMovies.remove(selectedMovie);
        movieList.refresh();
        selectedMovie = null;
    }

    @FXML
    private void handleBack() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("manager-rooms-view.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}
