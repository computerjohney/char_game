package com.computerjohney.char_game.config;

public class GameConfig {

    /**
     * Created by goran on 22/08/2016.
     */

        public static final float WIDTH = 600f; // pixels
        public static final float HEIGHT = 1000f; // pixels

        public static final float HUD_WIDTH = 480f; // world units, small as they are2400
        public static final float HUD_HEIGHT = 800f; //

        public static final float WORLD_WIDTH = 6.0f; // world units
        public static final float WORLD_HEIGHT = 10.0f; // world units

        public static final float WORLD_CENTER_X = WORLD_WIDTH / 2f; // world units
        public static final float WORLD_CENTER_Y = WORLD_HEIGHT / 2f; // world units

        //public static final float MAX_PLAYER_X_SPEED = 0.25f; // max player speed
        public static final float BRICK_SPAWN_TIME = 1f; //1.75f; // spawn obstacle every interval
        public static final float SCORE_MAX_TIME = 1.25f; // add score every interval seconds

        public static final int LIVES_START = 1; // lives on start

        public static final float EASY_BRICK_SPEED = 0.01f;
        public static final float MEDIUM_BRICK_SPEED = 0.15f;
        public static final float HARD_BRICK_SPEED = 0.18f;

        //public static final float PLAYER_BOUNDS_RADIUS = 0.4f; // world units
        //public static final float PLAYER_SIZE = 2 * PLAYER_BOUNDS_RADIUS; // world units

        public static final float BRICK_WIDTH = 1.44f; // world units
        public static final float BRICK_HEIGHT = 0.24f; // world units

        // thinking I've got a 3 pixel border I want around the block/brick, so need a 3 pixel buffer around the world
        // to prevent rendering border outside the world
        // 3 pixels = 3/80 = 0.0375 world units
        public static final float WORLD_BORDER = 0.075f;

        private GameConfig() {}



}
