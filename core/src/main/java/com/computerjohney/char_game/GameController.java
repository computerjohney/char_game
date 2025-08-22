package com.computerjohney.char_game;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Logger;
import com.computerjohney.char_game.config.DifficultyLevel;
import com.computerjohney.char_game.config.GameConfig;
import com.computerjohney.char_game.entity.Background;
import com.computerjohney.char_game.entity.Brick;
import com.computerjohney.char_game.entity.BrickState;

//import java.io.File;
//import java.io.IOException;

//import com.KaMauTeWehi.entity.Player;

public class GameController {

    //  == constants ==
    private static final Logger log = new Logger(GameController.class.getName(), Logger.DEBUG);

    // == attributes ==
    //private Player player;

    // brickState are the ones I create to start with in init
    // each texture generated in createNewBrickState()
    // bp.obtain generic bricks and init them
    //
    private Array<BrickState> brickStates;

    private final Array<Brick> activeBricks = new Array<Brick>();

    private final BrickPool bp = new BrickPool(20, 25);

    // keeps track of BrickState in brickStates
    private int brickStateIndex = 0;

    private float brickTimer;
    private float scoreTimer;

    private int lives = GameConfig.LIVES_START;
    private int score; // default 0
    private int displayScore;  // same as score but displayed, uses delta
    // enum class...
    private DifficultyLevel difficultyLevel = DifficultyLevel.HARD;

    private Background background;

    private String[] wordArray;


    // == constructor ==
    public GameController(String[] wordArray) {
        this.wordArray = wordArray;
        init();
    }

    // == init ==
    private void init() {
        // create player
        //player = new Player();

        // calc position
        //float halfPlayerSize = GameConfig.PLAYER_SIZE / 2f;
        //float startPlayerX = GameConfig.WORLD_WIDTH / 2f - halfPlayerSize;
        //float startPlayerY = 1 - halfPlayerSize;

        //float startPlayerX = 4;  //GameConfig.WORLD_WIDTH / 2;
        //float startPlayerY = 1;

        // position player
        //player.setPosition(startPlayerX, startPlayerY);

        // populate brickstates
        brickStates = new Array<BrickState>();

       for(int n = 0; n < wordArray.length; n++) {

           BrickState bs = new BrickState(n, wordArray[n]);
           brickStates.add(
                   bs
           );

       }



        // create background - slows us down but good for debug/config
        background = new Background();
        background.setPosition(0,0);
        background.setSize(GameConfig.WORLD_WIDTH, GameConfig.WORLD_HEIGHT);    // WORLD UNITS!!!


    }

    // == public methods ==

    // gonna use this in GameScreen so public...
    public void update(float delta) {

        if(isGameOver()) {
            log.debug("Game over!!!");
            return;
        }
        //updatePlayer();
        updateBricks(delta);
        updateScore(delta);
        updateDisplayScore(delta);

//        if(isPlayerCollidingWithObstacle()) {
//            //  alive = false;    // for testing
//            log.debug("Collision Detected");
//            lives--;
//
//            if(isGameOver()) {
//                log.debug("Game Over!!!");
//            } else {
//                restart();
//            }
//        }
    }

    //public Player getPlayer() {
    //    return player;
    //}
    public Array<Brick> getActiveBricks() {
        return activeBricks;
    }

    public Background getBackground() { return background; }

//    public int getLives() {
//        return lives;
//    }

    public int getBrickStateIndex() {
        return brickStateIndex;
    }

    public String[] getWordArray() {
        return wordArray;
    }

    public int getScore() {
        return score;
    }

    public boolean isGameOver() {

        return lives <= 0;

        // or live forever...
        // return false;
    }

    // == private methods ==

    private void respawn() {
        bp.freeAll(activeBricks);
        activeBricks.clear();

        // tracks the BrickState in brickStates array
        brickStateIndex = 0;

        //player.setPosition(startPlayerX, startPlayerY);
    }


    private void updateBricks(float delta) {

        // get new brick ( from a pool)
        if(brickStateIndex < wordArray.length) getBrick();

        for(Brick brick : activeBricks) {
            brick.update();
        }


        removePassedBricks(delta);
    }


    private void getBrick() {
        //brickTimer += delta;

        //if(brickTimer >= GameConfig.BRICK_SPAWN_TIME)  {
        // 3 pixel border to show around the block possibly
            float min = 0 + GameConfig.WORLD_BORDER;
            float max = GameConfig.WORLD_WIDTH - (GameConfig.BRICK_WIDTH + GameConfig.WORLD_BORDER);

            float brickX = MathUtils.random(min, max);

            // world units...
            // yes it's a weird looking hack, each brick is positioned higher up than
            // the last to spread them out to start with
            float brickY = GameConfig.WORLD_HEIGHT + (float)brickStateIndex;

            // get a new brick to show and init it with a texture
            //
            Brick b = bp.obtain();
            log.debug("brick obtained from pool ");

            //BrickState bs = brickStates.pop();
            BrickState bs = brickStates.get(brickStateIndex++);

            // GOT TO INIT each b here, give it ref to texture file
            b.init(brickX, brickY, bs.getBrickTextureNumber(), bs.getText());

            // add to our array of bricks so we can access them in our render method
            activeBricks.add(b);
            log.debug("brick added to activeBricks");
            log.debug("brick X " + b.getX());
            log.debug("brick Y " + b.getY());
            log.debug("brick texture number/id " + b.getBrickTextureNumber());
            log.debug("brick text " + b.getBrickText());

            //System.out.println(bp.getFree());
            log.debug("Now free in bp brick pool " + bp.getFree());


    }


    private void removePassedBricks(float delta) {

        // bullet is off screen so free it and then remove it
        //bp.free(brick); // place back in pool
        //activeBullets.removeValue(bullet, true); // remove bullet from our array so we don't render it anymore
        // check some obstacles so .first is ok...
        if(activeBricks.size >= 1) {
            Brick first = activeBricks.first();

            // 3 pixel border to show around the block
            float minBrickY = 0 - (GameConfig.BRICK_HEIGHT + GameConfig.WORLD_BORDER);

            if(first.getY() < minBrickY) {
                activeBricks.removeValue(first, true);     // checks identity

                bp.free(first);
            }
        } else {
           respawn();
           updateBricks(delta);
        }
    }


    private void updateScore(float delta) {
        scoreTimer += delta;

        if (scoreTimer >= GameConfig.SCORE_MAX_TIME) {
            score += MathUtils.random(1, 5);            // inclusive, exclusive 1-4
            scoreTimer = 0.0f;
        }
    }


    // score based on time but jumps too much so smoother...
    private void updateDisplayScore(float delta) {
        if (displayScore < score) {
            displayScore = Math.min(
                    score,
                    displayScore + (int) (60 * delta)       // 1 sec at 60 fps
            );
        }
    }



//    private boolean isPlayerCollidingWithObstacle() {
//        for (Brick obstacle : obstacles) {
//            if(obstacle.isNotHit() && obstacle.isPlayerColliding(player)) {
//                return true;
//            }
//        }
//
//        return false;
//    }
//
//    private void updatePlayer() {
//
//        float xSpeed = 0;
//
//        // should really separate input handling to its own class
//
//        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
//            xSpeed = GameConfig.MAX_PLAYER_X_SPEED;
//        } else if(Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
//            xSpeed = -GameConfig.MAX_PLAYER_X_SPEED;
//        }
//
//        // update x coords
//        //x += xSpeed;
//        //updateBounds();
//
//        // called in GameObjectBase
//        //setX(getX() + xSpeed);
//        player.setX(player.getX() + xSpeed);
//
//        // prints screeds...
//        //log.debug("playerX = " + player.getX() + " playerY = " + player.getY());
//
//        // this code got put into controller above (handle input.isKeyPressed)
//        //player.update();
//
//        blockPlayerFromLeavingTheWorld();
//    }
//
//
//    private void  blockPlayerFromLeavingTheWorld() {
//
//        float playerX = MathUtils.clamp(
//                player.getX(),                                               // val
//                //player.getWidth() / 2,                                  // min
//                0,                                                      // texture drawn from left bottom
//                GameConfig.WORLD_WIDTH - player.getWidth()          // max
//        );
//
//        player.setPosition(playerX, player.getY());
//    }


}
