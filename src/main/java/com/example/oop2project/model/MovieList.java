package com.example.oop2project.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;

/**
 * Stores the collection of movies available in the application.
 * Uses an ObservableList so that changes to the movie collection
 * can automatically be reflected in JavaFX user interface components.
 *
 * @author Felix Leblanc Roy
 */
public class MovieList {

    /**
     * Observable list containing all movies in the application.
     * The list is static so it can be accessed throughout the application.
     */
    @FXML
    public static ObservableList<Movie> aMovies =  FXCollections.observableArrayList();

}
