package com.computerjohney.char_game;

import com.badlogic.gdx.utils.Logger;
import com.badlogic.gdx.utils.Pool;
import com.computerjohney.char_game.entity.Brick;
import com.computerjohney.char_game.util.ViewportUtils;

public class BrickPool extends Pool<Brick> {

    private static final Logger log = new Logger(ViewportUtils.class.getName(), Logger.DEBUG);

    // constructor with initial object count and max object count
    // max is the maximum of object held in the pool and not the
    // maximum amount of objects that can be created by the pool
    public BrickPool(int init, int max){
        super(init,max);
    }

    // make pool with default 16 initial objects and no max
    public BrickPool(){
        super();
    }

    // method to create a single object
    @Override
    protected Brick newObject() {
        log.debug("Creating new brick");
        return new Brick();
    }

}
