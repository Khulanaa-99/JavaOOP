package test2;
import java.util.Random;


public class Player {
    Songs[] songs;
    Songs[] songsTemp;
    Songs[] history;




    private int songCount;
    public int currentSong;
    
    Player() {
        songs = new Songs[100];
        history = new Songs[100];
        
        songCount=0;
        currentSong=0;
    }
    
    public void addSong(Songs song)
    {
        songs[songCount]=song;
        this.songCount++;
    }
    
    public void playSong()
    {
        songs[currentSong].printSong();
        history[0]=songs[currentSong];
    }
    
    public void nextSong()
    {
        currentSong++;
    }
    public void previousSong()
    {
        currentSong--;
    }
    
    public int getTotalSong()
    {
        return songCount;
    }
    
    public void playRandom()
    {
        Random generator=new Random();
        int rnd=generator.nextInt(this.songCount);
        this.currentSong=rnd;
    }
    
}