package com.example.oop2project.model;

import java.time.LocalDateTime;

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

    public static void importScreenings() {
        Screening screening1 = new Screening(1, 101, 0);
        screening1.setDateTime(LocalDateTime.of(2026, 12, 10, 18, 30));

        Screening screening2 = new Screening(2, 102, 1);
        screening2.setDateTime(LocalDateTime.of(2026, 12, 10, 21, 0));

        Screening screening3 = new Screening(3, 101, 2);
        screening3.setDateTime(LocalDateTime.of(2026, 12, 11, 14, 15));

        Screening screening4 = new Screening(4, 103, 3);
        screening4.setDateTime(LocalDateTime.of(2026, 12, 11, 19, 45));

        Screening screening5 = new Screening(5, 102, 4);
        screening5.setDateTime(LocalDateTime.of(2026, 12, 12, 16, 0));

        ScreeningList.aScreenings.add(screening1);
        ScreeningList.aScreenings.add(screening2);
        ScreeningList.aScreenings.add(screening3);
        ScreeningList.aScreenings.add(screening4);
        ScreeningList.aScreenings.add(screening5);
    }
}
