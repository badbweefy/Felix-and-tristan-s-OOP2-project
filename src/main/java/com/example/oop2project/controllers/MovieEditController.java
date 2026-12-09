package com.example.oop2project.controllers;

import com.example.oop2project.model.*;
import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;
import static com.example.oop2project.model.MovieList.aMovies;

/**
 * Controller responsible for managing movies in the manager interface.
 * Allows managers to add, edit, and delete movies, as well as navigate
 * back to the manager view.
 *
 * @author Felix Leblanc Roy
 */
public class MovieEditController {
    private Movie aSelectedMovie;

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

    /**
     * Populates the movie ListView with the application's observable
     * list of movies.
     */
    public void setMovies() {
        this.movieList.setItems(aMovies);
    }

    /**
     * Initializes the controller by populating the movie ListView.
     */
    @FXML
    private void initialize() {
        setMovies();
    }

    /**
     * Adds a new movie using the title and runtime entered in the text fields.
     * Displays a warning if information is missing or an error if the
     * runtime is not a valid integer.
     */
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

    /**
     * Handles the selection and modification of a movie.
     * When the Edit button is clicked, loads the selected movie's
     * information into the text fields. When Save is clicked, updates
     * the selected movie with the entered information.
     *
     * Displays appropriate alerts if no movie is selected, information
     * is missing, or the runtime is invalid.
     */
    @FXML
    private void handleEdit() {
        if(this.editButton.getText().equals("Edit")) {
            aSelectedMovie = movieList.getSelectionModel().getSelectedItem();

            if (aSelectedMovie == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("No Movie Selected");
                alert.setContentText("Please select a movie to edit.");
                alert.showAndWait();
                return;
            }

            movieNameField.setText(aSelectedMovie.getTitle());
            runtimeField.setText(String.valueOf(aSelectedMovie.getRuntime()));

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

                aSelectedMovie.setTitle(movieName);
                aSelectedMovie.setRuntime(runtime);

                movieList.refresh();

                movieNameField.clear();
                runtimeField.clear();

                editButton.setText("Edit");
                aSelectedMovie = null;

            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid Runtime");
                alert.setContentText("Runtime must be a valid number.");
                alert.showAndWait();
            }
        }
    }

    /**
     * Deletes the currently selected movie from the observable movie list.
     * Displays a warning if no movie has been selected.
     */
    @FXML
    private void handleDelete() {
        aSelectedMovie = movieList.getSelectionModel().getSelectedItem();

        if (aSelectedMovie == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Movie Selected");
            alert.setContentText("Please select a movie to delete.");
            alert.showAndWait();
            return;
        }

        aMovies.remove(aSelectedMovie);
        aSelectedMovie = null;
    }

    /**
     * Returns to the manager view.
     *
     * @throws IOException if the manager FXML file cannot be loaded
     */
    @FXML
    private void handleBack() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("manager-view.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}
