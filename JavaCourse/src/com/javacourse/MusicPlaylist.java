package com.javacourse;
import java.util.LinkedList;
public class MusicPlaylist {

	public static void main(String[] args) {
		//Create a LinkedList with five songs
		LinkedList<String> playlist = new LinkedList<>();

        playlist.add("Blinding Lights");
        playlist.add("Shape of You");
        playlist.add("Perfect");
        playlist.add("Believer");
        playlist.add("Faded");

        System.out.println("Original playlist: " + playlist);
      //Add a new song at the beginning
        playlist.addFirst("Levitating");
        System.out.println("After adding at beginning: " + playlist);
      //Add another song at the end
        playlist.addLast("Stay");
        System.out.println("After adding at end: " + playlist);
        //Remove a song by its name
        playlist.remove("Perfect");
        System.out.println("After removing Perfect: " + playlist);
      //Display the first and last songs
        System.out.println("First song: " + playlist.getFirst());
        System.out.println("Last song: " + playlist.getLast());
      //Display the total number of songs
        System.out.println("Total songs: " + playlist.size());
	}

}
