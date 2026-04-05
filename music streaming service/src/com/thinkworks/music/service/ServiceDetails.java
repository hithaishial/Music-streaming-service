package com.thinkworks.music.service;
import com.thinkworks.music.dto.Song;
import com.thinkworks.music.dto.User;
import com.thinkworks.music.dto.Artist;

public class ServiceDetails {

    public void printSongDetails(Song song){

        System.out.println("Song ID: " + song.getSongID());
        System.out.println("Title of the song: " + song.getTitle());
        System.out.println("Album: " + song.getAlbum());

    }

    public void printArtistDetails(Artist artist){

        System.out.println("Artist ID: " + artist.getArtistID());
        System.out.println("Artist name: " + artist.getName());
        System.out.println("Genre: " + artist.getGenre());
    }

    public void printSongList(Song[] songs){

        System.out.println("Printing songs list: ");
        if (songs != null){
            for (Song song: songs){
                if (song!= null) {
                    System.out.println("Song ID: " + song.getSongID() + ", Song title: " + song.getTitle() + ", Song album: " + song.getAlbum());
                }
            }
        }
        else System.out.println("the value is null, please re enter the value");

    }
    public void printUserDetails(User user){

        System.out.println("User ID: " + user.getUserID());
        System.out.println("Name of the user: " + user.getUserName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Subscription type: " + user.getSubscriptionType());
        System.out.println("Subscription price: " + user.getSubscriptionPrice());
    }

}
