package com.thinkworks.music.dto;

public class Artist {

    private String artistID;
    private String name;
    private String genre;
    private Song[] songs;

    public Artist(String artistID, String name, String genre) {
        this.artistID = artistID;
        this.name = name;
        this.genre = genre;
    }

    public String getArtistID() {
        return artistID;
    }

    public void setArtistID(String artistID) {
        this.artistID = artistID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }



}
