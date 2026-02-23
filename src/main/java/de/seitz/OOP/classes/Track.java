package de.seitz.OOP.classes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder // Wichtig für Vererbung!
public class Track implements Playable{
    private String trackName;
    private String artist;
    private String description;
    private UUID trackID;
    private int duration;
    private int size;

    public void play() {
        System.out.println("Playing track " + trackName);
    }

    public void stop() {
        System.out.println("Stopping track " + trackName);
    }
}

