package com.example.oop2project.model;

public class Movie {
    private int aRuntime;
    private String aTitle;
    private static int aMovieID = 0;


    public Movie(int pRuntime, String pTitle){
        setRuntime(pRuntime);
        setTitle(pTitle);
        setMovieID(aMovieID);
        aMovieID++;
    }

    public void setRuntime(int pRuntime){
        this.aRuntime = pRuntime;
    }

    public void setTitle(String pTitle){
        this.aTitle = pTitle;
    }
    private void setMovieID(int pMovieID){
        this.aMovieID = pMovieID;
    }

    public int  getRuntime() {
        return this.aRuntime;
    }
    public String getTitle() {
        return this.aTitle;
    }
    public int getMovieID() {
        return this.aMovieID;
    }

    @Override
    public String toString() {
        return getTitle();
    }

}
