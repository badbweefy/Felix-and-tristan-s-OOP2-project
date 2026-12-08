package com.example.oop2project.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;

public class MovieList {
    @FXML
    public static ObservableList<Movie> aMovies =  FXCollections.observableArrayList();

}
