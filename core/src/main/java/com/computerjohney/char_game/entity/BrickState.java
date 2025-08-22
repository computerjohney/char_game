package com.computerjohney.char_game.entity;

import com.badlogic.gdx.utils.Logger;
import com.computerjohney.char_game.util.ViewportUtils;

public class BrickState {


    private String text;
    //private String translation;

    // Default texture = 0
    private int brickTextureNumber = 0;

    public BrickState(int brickTextureNumber, String text) {
        this.brickTextureNumber = brickTextureNumber;
        this.text = text;
    }

    private static final Logger log = new Logger(ViewportUtils.class.getName(), Logger.DEBUG);


    public String getText() {
        return text;
    }

    public int getBrickTextureNumber() {
        return brickTextureNumber;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setBrickTextureNumber(int brickTextureNumber) {
        this.brickTextureNumber = brickTextureNumber;
    }


}
