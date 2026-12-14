package test2;

import java.util.Random;


public class Main {


    public static void main(String[] args) {


        Songs s1 = new Songs("Itgel yum shuu", "Boldbaatar", 90);
        Songs s2 = new Songs("3030", "Tamir", 85);
        Songs s3 = new Songs("Gangan tsagaan", "Gangbay", 105);
        Songs s4 = new Songs("Baby shark", "shark", 90);
        Songs s5 = new Songs("Minii muujgai", "168", 70);
        Songs s6 = new Songs("After part", "None", 87);
        
        
        Player odkoPlayer = new Player();
        odkoPlayer.addSong(s1);
        odkoPlayer.addSong(s2);
        odkoPlayer.addSong(s3);
        odkoPlayer.addSong(s4);
        odkoPlayer.addSong(s5);
        odkoPlayer.addSong(s6);
        
        Player javhaaPlayer = new Player();
        javhaaPlayer.addSong(s2);
        javhaaPlayer.addSong(s3);
        javhaaPlayer.addSong(s1);


        
        System.out.println("Total song: "+odkoPlayer.getTotalSong());
        odkoPlayer.playSong();
        
        javhaaPlayer.playRandom();
        javhaaPlayer.playSong();


    }


}