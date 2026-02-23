package de.seitz;

import java.util.*;
import java.lang.*;

import de.seitz.OOP.classes.LiveTrack;
import de.seitz.OOP.classes.Track;
import de.seitz.OOP.classes.User;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // user erstellen
        User user1 = new User("kek", "kek@gmail.com", UUID.randomUUID());
        User user2 = User.builder()
                .name("Alex")
                .email("nero@gmail.com")
                .id(UUID.randomUUID())
                .build();

        /*
        Erstellen der Tracks
        Mithilfe von Lombok @Super builder und named params
        nicht alle Werte müssen gesetzt werden
        sonst klassisch Track track = new Track(...)
         */
        Track track = Track.builder()
                .trackName("Hateful")
                .trackID(UUID.randomUUID())
                .duration(300)
                .build();

        LiveTrack rockAmRing = LiveTrack.builder()
                .trackName("Obsession Live")
                .trackID(UUID.randomUUID())
                .duration(200)
                // String[2] featureArray; => statische Größe, muss durchgelooped werden und keine higher order funcs
                .featureArray(new String[]{"Silent Planet", "Invent Animate"})
                .featureList(List.of("Silent Planet", "Invent Animate"))
                .build();

        // List ist ein Interface!!
        List<Track> playlist = new ArrayList<>();
        playlist.add(rockAmRing);
        playlist.add(track);

        // nur abspielen wenn auch live Track => Polymorphismus
        for (Track track1 : playlist) {
            if (track1 instanceof LiveTrack) {
                System.out.println("Nur live Tracks heute...");
                track1.play();
            }
        }

        // t → t.play wäre das gleiche, hier also einfach Methodenreferenz
        playlist.forEach(Track::play);

        playlist.stream()
                .filter(tr -> tr.getTrackName().contains("Live"))
                .map(tr -> tr.getTrackName().toUpperCase())
                .forEach(name -> System.out.println("ON STAGE: " + name));

        List<Track> filteredTracks = playlist.stream()
                .filter(t -> t.getDuration() > 200)
                .toList();


        for (Track filteredTrack : filteredTracks) {
            System.out.println(String.format("Track Name: %s, Track Duration: %d", filteredTrack.getTrackName(), filteredTrack.getDuration()));
        }

        List<String> features = rockAmRing.getFeatureList().stream()
                .filter(name -> name.contains("Planet"))
                //.map(name -> name.replace("Planet", "Silent"))
                .toList();

        for (String feature : features) {
            System.out.println(feature);
        }


        // Der Clue: ArrayList = mutable; List.of() imutable
        List<String> mutable = new ArrayList<String>(rockAmRing.getFeatureList());
        mutable.add("Thornhill");
        System.out.println(mutable);
        rockAmRing.play();

        List<String> bands = new LinkedList<String>(Arrays.asList("Bilmuri", "Resolve"));
        bands.add("Thornhill");
        bands.add("ERRA");

        bands.stream()
                .filter(s -> s.length() >= 10)
                .forEach(System.out::println);

        for (String band : bands) {
            System.out.println("Die Band: " + band);
        }

        Map<String, Integer> artistCount = new HashMap<>();

        artistCount.put("Thornhill", 12);
        artistCount.put("ERRA", 42);

        System.out.println(artistCount.get("ERRA")); // Ausgabe: 42
    }
    public static void mainr(String[] args){}
}
