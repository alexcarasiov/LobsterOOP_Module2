package org.example.gadgets;

import org.example.Playable;

public class VideoPlayer extends ElectronicDevice implements Playable {

    private String videoTitle = "";

    public VideoPlayer(String brand, String model, String color,
                       double price, int powerConsumption,
                       double weight) {
        super(brand, model, color, price, powerConsumption, weight);
    }

    @Override
    public void play() {
        System.out.println(getBrand() + " " +getModel() + " is playing.");
    }

    public String getVideoTitle() {
        return videoTitle;
    }

    public void setVideoTitle(String videoTitle) {
        this.videoTitle = videoTitle;
    }

    @Override
    public String toString() {
        return "VideoPlayer{" +
                "videoTitle='" + videoTitle + '\'' +
                '}';
    }

}
