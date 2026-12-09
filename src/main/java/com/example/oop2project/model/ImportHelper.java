package com.example.oop2project.model;

public class ImportHelper {

    public static void importMovies() {

        Movie movie1 = new Movie(120, "Avatar");
        Movie movie2 = new Movie(148, "Titanic");
        Movie movie3 = new Movie(95, "Toy Story");
        Movie movie4 = new Movie(130, "The Batman");
        Movie movie5 = new Movie(110, "Shrek");

        MovieList.aMovies.add(movie1);
        MovieList.aMovies.add(movie2);
        MovieList.aMovies.add(movie3);
        MovieList.aMovies.add(movie4);
        MovieList.aMovies.add(movie5);
    }
}
