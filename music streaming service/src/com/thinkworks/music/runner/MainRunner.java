package com.thinkworks.music.runner;
import com.thinkworks.music.dto.Song;
import com.thinkworks.music.dto.User;
import com.thinkworks.music.dto.Artist;
import com.thinkworks.music.enums.SubscriptionType;
import com.thinkworks.music.service.ServiceDetails;

public class MainRunner {

    public static void main(String[] args) {

        Artist artist = new Artist("wuer77", "AR Rehman", "pop");
        Artist artist1 = new Artist("wjehf7", "Charan Raj", "Filmi");

        Song s  = new Song("83475t", "esspresso", "Rock", artist);
        Song s1 = new Song("4846t", "dynamic", "pop", artist1);

        Song[] songs = {s, s1};

        User user = new User("3764ht", "hithaishi", "hitha@gmail.com", SubscriptionType.PREMIUM, 699);

        ServiceDetails details = new ServiceDetails();
        details.printSongList(songs);

        System.out.println("printing song details: ");
        details.printSongDetails(s);
        details.printSongDetails(s1);

        System.out.println(" ");

        System.out.println("printing artist details: ");
        details.printArtistDetails(artist);

        System.out.println(" ");

        System.out.println("printing user details: ");
        details.printUserDetails(user);
    }
}
