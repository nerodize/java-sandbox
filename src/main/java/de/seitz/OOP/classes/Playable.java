package de.seitz.OOP.classes;

interface Playable {
    void play();

    void stop();

    default String getFormattedDuration() {
        return "0:00";
    }
}
