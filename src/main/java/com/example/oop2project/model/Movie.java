package com.example.oop2project.model;

/**
 * Represents a movie in the application.
 * Each movie has a title, runtime, and unique auto-incremented ID.
 *
 * @author Felix Leblanc Roy
 */
public class Movie {
    private int aRuntime;
    private String aTitle;
    private static int aMovieIncrementID = 0;
    private int aMovieID;

    /**
     * Constructs a Movie with the specified runtime and title.
     * Automatically assigns a unique ID to the movie.
     *
     * @param pRuntime the runtime of the movie in minutes
     * @param pTitle the title of the movie
     */
    public Movie(int pRuntime, String pTitle){
        setRuntime(pRuntime);
        setTitle(pTitle);
        setMovieID(aMovieIncrementID);
        aMovieIncrementID++;
    }

    /**
     * Sets the runtime of the movie.
     *
     * @param pRuntime the new runtime of the movie in minutes
     */
    public void setRuntime(int pRuntime){
        this.aRuntime = pRuntime;
    }

    /**
     * Sets the title of the movie.
     *
     * @param pTitle the new title of the movie
     */
    public void setTitle(String pTitle){
        this.aTitle = pTitle;
    }

    /**
     * Sets the unique ID of the movie.
     *
     * @param pMovieID the ID assigned to the movie
     */
    private void setMovieID(int pMovieID){
        this.aMovieID = pMovieID;
    }

    /**
     * Gets the runtime of the movie.
     *
     * @return the movie's runtime in minutes
     */
    public int  getRuntime() {
        return this.aRuntime;
    }

    /**
     * Gets the title of the movie.
     *
     * @return the movie's title
     */
    public String getTitle() {
        return this.aTitle;
    }

    /**
     * Gets the unique ID of the movie.
     *
     * @return the movie's unique ID
     */
    public int getMovieID() {
        return this.aMovieID;
    }

    /**
     * Overrides the toString() to make it return the title.
     *
     * @return the movie's title
     */
    @Override
    public String toString() {
        return getTitle();
    }

}
