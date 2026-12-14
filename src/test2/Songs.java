package test2;

public class Songs {
    public String title;
    public String artist;
    int duration;


    Songs(String title, String artist, int duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }


    public void printSong() {
        System.out.println(title + " - " + duration / 60 + ":" + duration % 60 + " " + artist);
    }
}
