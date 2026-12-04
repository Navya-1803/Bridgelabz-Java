import java.util.LinkedList;

/*
 * Scenario: Music Playlist Management System
 *
 * A music streaming application wants to manage songs
 * using Java's LinkedList.
 *
 * Requirements:
 * 1. Use LinkedList to store song names.
 * 2. Add and remove songs from the playlist.
 * 3. Play the next and previous songs.
 * 4. Maintain the current song position.
 * 5. Display all songs in the playlist.
 * 6. Handle empty playlist and boundary conditions.
 */

class MusicPlaylist {

    private LinkedList<String> songs;

    // Stores the index of the currently selected song.
    private int currentIndex;

    public MusicPlaylist() {
        songs = new LinkedList<>();
        currentIndex = -1;
    }

    // Add a song to the playlist.
    public void addSong(String song) {

        songs.add(song);

        // Select the first song automatically.
        if (currentIndex == -1) {
            currentIndex = 0;
        }

        System.out.println(song + " added to playlist.");
    }

    // Remove a song from the playlist.
    public void removeSong(String song) {

        int index = songs.indexOf(song);

        if (index == -1) {
            System.out.println("Song not found.");
            return;
        }

        songs.remove(index);

        // Update current song position after removal.
        if (songs.isEmpty()) {
            currentIndex = -1;
        } else if (index < currentIndex) {
            currentIndex--;
        } else if (index == currentIndex) {
            currentIndex = Math.min(index, songs.size() - 1);
        }

        System.out.println(song + " removed from playlist.");
    }

    // Play the next song.
    public void playNext() {

        if (songs.isEmpty()) {
            System.out.println("Playlist is empty.");
        } else if (currentIndex == songs.size() - 1) {
            System.out.println("You are at the last song.");
        } else {
            currentIndex++;
            System.out.println("Now Playing: " + songs.get(currentIndex));
        }
    }

    // Play the previous song.
    public void playPrevious() {

        if (songs.isEmpty()) {
            System.out.println("Playlist is empty.");
        } else if (currentIndex == 0) {
            System.out.println("You are at the first song.");
        } else {
            currentIndex--;
            System.out.println("Now Playing: " + songs.get(currentIndex));
        }
    }

    // Display all songs.
    public void displayPlaylist() {

        if (songs.isEmpty()) {
            System.out.println("Playlist is empty.");
            return;
        }

        System.out.println("\n===== MUSIC PLAYLIST =====");

        for (int i = 0; i < songs.size(); i++) {

            if (i == currentIndex) {
                System.out.println("-> " + songs.get(i) + " (Current Song)");
            } else {
                System.out.println(songs.get(i));
            }
        }
    }
}

public class MusicPlaylistSystem {

    public static void main(String[] args) {

        MusicPlaylist playlist = new MusicPlaylist();

        // Adding songs.
        playlist.addSong("Perfect");
        playlist.addSong("Shape of You");
        playlist.addSong("Believer");
        playlist.addSong("Let Me Down Slowly");

        playlist.displayPlaylist();

        System.out.println("\n===== PLAY NEXT =====");
        playlist.playNext();
        playlist.playNext();

        System.out.println("\n===== PLAY PREVIOUS =====");
        playlist.playPrevious();

        System.out.println("\n===== REMOVE SONG =====");
        playlist.removeSong("Believer");

        playlist.displayPlaylist();

        System.out.println("\n===== FINAL PLAYLIST =====");
        playlist.displayPlaylist();
    }
}