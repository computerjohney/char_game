package com.computerjohney.char_game.entity;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

//import com.badlogic.gdx.math.Circle;

public abstract class GameObjectBase {

    private float x;  // position default to 0
    private float y;

    private float width = 1;     // init to 1 in case not set!
    private float height = 0.5f;

    //private Circle bounds;  // for collision
    private Rectangle bounds;

    public GameObjectBase(float width) {

        this.bounds = new Rectangle(x, y, width, height);
    }

    public void drawDebug(ShapeRenderer renderer) {

        renderer.x(bounds.x, bounds.y, 0.1f);                           // world units

        renderer.rect(bounds.x, bounds.y, bounds.width, bounds.height);

    }

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
        updateBounds();
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public void setX(float x) {
        this.x = x;
        updateBounds();
    }

    public void setY(float y) {
        this.y = y;
        updateBounds();
    }

    public void setSize(float width, float height) {

        this.width = width;
        this.height = height;
        updateBounds();
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    public Rectangle getBounds() {
        return bounds;
    }


    // keep bounds with player/obstacle etc! Fix position of bounds by 1/2 because texture drawn from bottom left
    public void updateBounds() {

//        float halfWidth = width / 2f;
//        float halfHeight = height / 2f;


        bounds.setPosition(x , y);
    }


}
