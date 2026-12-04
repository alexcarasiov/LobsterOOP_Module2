package org.example.gadgets.controller;

import org.example.Playable;

import java.util.List;

public class MediaController {

    public void playMedia(List<Playable> listObj) {
        listObj.forEach(Playable::play);
    }


}
