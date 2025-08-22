package com.computerjohney.char_game.config;

/**
 * ENUM CLASS !!!  Created by goran on 27/08/2016.
 */
public enum DifficultyLevel {

    // auto public static final CONSTANTS, can == or switch (unlike strings!!!) Gets them here from GameConfig...

    EASY(GameConfig.EASY_BRICK_SPEED),
    MEDIUM(GameConfig.MEDIUM_BRICK_SPEED),
    HARD(GameConfig.HARD_BRICK_SPEED);

    private final float brickSpeed;

    // can't call this constructor - always gets called automagically when enum 1st used
    DifficultyLevel(float obstacleSpeed) {
        this.brickSpeed = obstacleSpeed;
    }

    public float getBrickSpeed() {
        return brickSpeed;
    }

    public boolean isEasy() {
        return this == EASY;
    }

    public boolean isMedium() {
        return this == MEDIUM;
    }

    public boolean isHard() {
        return this == HARD;
    }
}
