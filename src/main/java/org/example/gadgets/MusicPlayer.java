package org.example.gadgets;

import org.example.Playable;

public class MusicPlayer extends ElectronicDevice implements Playable {

    private String soundTitle = "";

    public MusicPlayer(String brand, String model, String color,
                       double price, int powerConsumption, double weight) {
        super(brand, model, color, price, powerConsumption, weight);
    }

    @Override
    public void play() {
        System.out.println(getBrand() + " " +getModel() + " is playing.");
    }

    public String getSoundTitle() {
        return soundTitle;
    }

    public void setSoundTitle(String soundTitle) {
        this.soundTitle = soundTitle;
    }

    @Override
    public String toString() {
        return "MusicPlayer{" +
                "soundTitle='" + soundTitle + '\'' +
                '}';
    }

}
