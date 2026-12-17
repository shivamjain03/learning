package com.example.learning_shivam.design_patterns.structure.facade;

public class FacadeExample {
    /*
    The Facade design pattern provides a simplified, unified interface to a complex system of classes, a library, or a framework.
     It hides the complexity of the subsystem and makes it easier for the client to use.

     good exaple is API gateway as well
     */
    public static void main(String[] args) {
        HomeTheaterFacade homeTheater = new HomeTheaterFacade();
        int dimmingPercentage = 12;
        int volumeLevel = 23;
        homeTheater.watchMovie(dimmingPercentage, volumeLevel);
    }
}

class HomeTheaterFacade {

    private DVDPlayer dvdPlayer;
    private Projector projector;
    private SoundSystem soundSystem;
    private LightingControl lightingControl;

    public HomeTheaterFacade() {
        this.dvdPlayer = new DVDPlayer();
        this.projector = new Projector();
        this.soundSystem = new SoundSystem();
        this.lightingControl = new LightingControl();
    }

    public void watchMovie(int dimmingPercentage, int volumeLevel) {
        System.out.println("Get ready to watch a movie");

        // TODO: Dim the lights to the specified percentage
        lightingControl.dim(dimmingPercentage);
        // TODO: Turn on the projector
        projector.on();
        // TODO: Set the projector input to DVD
        projector.setInput();
        // TODO: Turn on the sound system.
        soundSystem.on();
        // TODO: Set the sound system volume to the specified level.
        soundSystem.setVolume(volumeLevel);
        // TODO: Play the DVD.
        dvdPlayer.play();
        System.out.println("Movie is ready to watch!");
    }
}

class DVDPlayer {
    public void play() {
        System.out.println("DVD Player: Playing the movie");
    }
    public void pause() {
        System.out.println("DVD Player: Paused the movie");
    }
    public void stop() {
        System.out.println("DVD Player: Stopped the movie");
    }
}
class Projector {
    public void on() {
        System.out.println("Projector: Turned on");
    }
    public void off() {
        System.out.println("Projector: Turned off");
    }
    public void setInput() {
        System.out.println("Projector: Input set to DVD");
    }
}
class SoundSystem {
    public void on() {
        System.out.println("Sound System: Turned on");
    }
    public void off() {
        System.out.println("Sound System: Turned off");
    }
    public void setVolume(int level) {
        System.out.println("Sound System: Volume set to " + level);
    }
}
class LightingControl {
    public void dim(int level) {
        System.out.println("Lighting Control: Dimming lights to " + level + "%");
    }
    public void on() {
        System.out.println("Lighting Control: Lights are on");
    }
    public void off() {
        System.out.println("Lighting Control: Lights are off");
    }
}