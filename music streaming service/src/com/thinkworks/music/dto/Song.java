package com.thinkworks.music.dto;

public class Song {

    private String songID;
    private String title;
    private String album;

    public Song(String songID, String title, String album) {
        this.songID = songID;
        this.title = title;
        this.album = album;
    }

    public String getSongID() {
        return songID;
    }

    public void setSongID(String songID) {
        this.songID = songID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

}
