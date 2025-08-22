package com.computerjohney.char_game.entity;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Logger;
import com.badlogic.gdx.utils.Pool;
import com.computerjohney.char_game.config.GameConfig;
import com.computerjohney.char_game.util.ViewportUtils;

public class Brick extends GameObjectBase implements Pool.Poolable {

    //see https://github.com/libgdx/libgdx/wiki/Memory-management
    // needs to be generic with a init for state

    //private static final float BOUNDS_RADIUS = 0.3f; // world units
    //public static final float SIZE = 2 * BOUNDS_RADIUS;
    // just in case not set...
    //private float ySpeed = GameConfig.HARD_BRICK_SPEED;
    private float ySpeed = GameConfig.EASY_BRICK_SPEED;

    private boolean isSelected = false;

    private int brickTextureNumber;
    private String brickText;
    private static final Logger log = new Logger(ViewportUtils.class.getName(), Logger.DEBUG);
    private float brickWidth = GameConfig.BRICK_WIDTH;

    // needs to be no-arg constructor if pooling because it uses reflection!
    public Brick() {

        super(GameConfig.BRICK_WIDTH);
        setSize(GameConfig.BRICK_WIDTH, GameConfig.BRICK_HEIGHT);
    }

//    public void setBrickID() {
//        // set ID to next available for the class
//        brickTextureNumber = brickID;
//        brickID++;
//    }


    /**
     * Initialize the brick. Call this method after getting a brick from the pool.
     */
    public void init(float posX, float posY, int brickTextureNumber, String brickText) {
        super.setPosition(posX,  posY);
        this.brickTextureNumber = brickTextureNumber;
        this.brickText = brickText;
        //setSize(brickWidth, GameConfig.BRICK_HEIGHT);
    }


    @Override
    public void reset() {
        // return from pool new again
        log.debug("brickID: "+brickTextureNumber + " reset");
        brickTextureNumber = 0;
        // back to top
        setY(GameConfig.WORLD_HEIGHT);
        setSize(GameConfig.BRICK_WIDTH, GameConfig.BRICK_HEIGHT);
        // hit = false;

    }


    public void update() {
        //setPosition(getX(), getY() - ySpeed);     // moving down
        setY(getY() - ySpeed);
    }


//    public boolean isPlayerColliding(Player player) {
//
//        Circle playerBounds = player.getBounds();
//        boolean overlaps = Intersector.overlaps(playerBounds, getBounds());
//        hit = overlaps;     // sets true
//        return overlaps;
//
//    }

    public boolean isSelected() {
        return isSelected;
    }
    public boolean setSelected() {
        this.isSelected = true;
        return true;
    }

    public void setYSpeed(float ySpeed) {
        this.ySpeed = ySpeed;
    }


    public int getBrickTextureNumber() {
        return brickTextureNumber;
    }

    public String getBrickText() { return brickText; }

    public Rectangle getBounds() {

        Rectangle bounds = super.getBounds();
        return bounds;
    }
}
