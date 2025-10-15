package com.computerjohney.char_game;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.computerjohney.char_game.assets.AssetDescriptors;
import com.computerjohney.char_game.assets.AssetPaths;
import com.computerjohney.char_game.config.GameConfig;
import com.computerjohney.char_game.entity.Background;
import com.computerjohney.char_game.entity.Brick;
import com.computerjohney.char_game.util.GdxUtils;
import com.computerjohney.char_game.util.ViewportUtils;
import com.computerjohney.char_game.util.debug.DebugCameraController;

public class GameRenderer implements Disposable {

    // == attributes ==
    private OrthographicCamera camera;
    private Viewport viewport;
    private ShapeRenderer renderer;

    private OrthographicCamera hudCamera;
    private Viewport hudViewport;

    private OrthographicCamera textCamera;
    private Viewport textViewport;

    private SpriteBatch batch;

    private BitmapFont font;
    private BitmapFont font20;

    private final GlyphLayout layout = new GlyphLayout();   // final - doesn't change every frame
    //private GlyphLayout layout20 = new GlyphLayout();   // not ??? final - doesn't change every frame

    private DebugCameraController debugCameraController;

    private final GameController controller;
    private final AssetManager assetManager;
    private final AssetManager pixManager;

    private Texture backgroundTexture;
    private String path;
    private TextureAtlas atlas;
    private Array<TextureRegion> brickTexts = new Array<TextureRegion>();
    private Array<TextureRegion> selectors = new Array<TextureRegion>();

    // == constructor ==
    public GameRenderer(AssetManager assetManager, AssetManager pixManager, GameController controller, String path) {

        this.assetManager = assetManager;
        this.pixManager = pixManager;
        this.controller = controller;
        this.path = path;

         init();
    }

    // == init ==
    // Todo 3 things here
    // use assetmanager
    // pre-render the set of blocks, each block uses length of word
    // use proper ui fonts with antialiasing etc
    private void init() {

        camera = new OrthographicCamera();
        // world units...
        viewport = new FitViewport(GameConfig.WORLD_WIDTH, GameConfig.WORLD_HEIGHT,camera);

        renderer = new ShapeRenderer();

        hudCamera = new OrthographicCamera();
        hudViewport = new FitViewport(GameConfig.HUD_WIDTH, GameConfig.HUD_HEIGHT, hudCamera);

        textCamera = new OrthographicCamera();
        textViewport = new FitViewport(GameConfig.WIDTH, GameConfig.HEIGHT, textCamera);

        font = new BitmapFont(Gdx.files.internal(AssetPaths.UI_FONT));
        font20 = new BitmapFont(Gdx.files.internal("fonts/freeSerif.fnt"));
        font20.setColor(Color.DARK_GRAY);

        // create debugCameraController
        debugCameraController = new DebugCameraController();
        debugCameraController.setStartPosition(GameConfig.WORLD_CENTER_X, GameConfig.WORLD_CENTER_Y);

        //playerTexture = new Texture(Gdx.files.internal("gameplay/player.png"));
        //obstacleTexture = new Texture(Gdx.files.internal("gameplay/obstacle.png"));
        //img = new Texture(Gdx.files.internal("gameplay/obstacle-text.png"));

        //backgroundTexture = new Texture(Gdx.files.internal("gameplay/background.png"));
        // better = assetDescriptors
        //playerTexture = assetManager.get(AssetDescriptors.PLAYER);
        //obstacleTexture = assetManager.get(AssetDescriptors.OBSTACLE);
        backgroundTexture = assetManager.get(AssetDescriptors.BACKGROUND);

        // need about 40 files block-text0 to block-text39
        // they would get asset manager allocated to a map thingy
        // each brick object needs to have the text as a field (to match in game)

        atlas = pixManager.get( path + "incremental.atlas");

        for (int n = 0; n < controller.getWordArray().length; n++) {
            //brickTexts.add((Texture) pixManager.get("com.computerjohney.Kupu/assets/gameplay/block-text" + n + ".png"));
            brickTexts.add(atlas.findRegion(path + "gameplay/block-text" + n + ".png"));
        }

        selectors.add(atlas.findRegion("gameplay/block24x144purple-outline.png"));

        batch = new SpriteBatch();
    }

    // == public methods ==
    public void render(float delta) {

        // EVERY FRAME
        // STARTED...
        //drawDebug();

        // keep these outside alive so can still control camera when dead
        debugCameraController.handleDebugInput(delta);
        debugCameraController.applyTo(camera);

        // Touch controls should be in a Model class - input control, they NEED viewport though
//        if(Gdx.input.isTouched() && !controller.isGameOver()) {
//
//            // touch coordinates start top left!!!
//            Vector2 screenTouch = new Vector2(Gdx.input.getX(), Gdx.input.getY());
//            // world unit coordinates...
//            worldTouch = viewport.unproject(new Vector2(screenTouch));
//
//            System.out.println("screenTouch = "+ screenTouch);
//            System.out.println("worldTouch = "+ worldTouch);

            //Player player = controller.getPlayer();
            //worldTouch.x = MathUtils.clamp(worldTouch.x, 0, GameConfig.WORLD_WIDTH - player.getWidth());
            //player.setX(worldTouch.x);

//                // generates screeds...
//                System.out.println(brick.getBounds());

//      IMPORTANT - THIS A KLUDGE SEE
//      https://stackoverflow.com/questions/18554126/using-unproject-correctly-in-java-libgdx/18555705#18555705
//      use a Stage and Actors!!! for GC efficiency
//
        if(Gdx.input.justTouched()){
            Vector3 touch = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touch);
            for (Brick brick : controller.getActiveBricks()) {
                if(brick.getY() < GameConfig.WORLD_HEIGHT) {
                    Rectangle rect = brick.getBounds();
                    if ( rect.contains(touch.x, touch.y)) {
                        Gdx.app.setLogLevel(Application.LOG_DEBUG);
                        Gdx.app.debug("TOUCHED", "touched: " + brick.getBrickText() );
                        brick.setSelected();
                    } else {
                        Gdx.app.setLogLevel(Application.LOG_DEBUG);
                        Gdx.app.debug("POSITION", "X touched: " + touch.x + " Y touched: " + touch.y);
                    }
                }
            }
        }

        // update world - EVERY FRAME
        //if(alive) {
        //update(delta);
        //}

        // clear screen - EVERY FRAME
        GdxUtils.clearScreen();

        renderGamePlay();

        // render ui/HUD
        renderUi();

        // render texts - slow and won't respond to resize etc
        //renderText();

        // render debug graphics  - EVERY FRAME
        renderDebug();

//        controller.update(delta);
//        renderer.render(delta);
//
//        if (controller.isGameOver()) {
//            game.setScreen(new MenuScreen(game));
//        }

    }

    public void resize(int width, int height) {

        //viewport.update(width, height);                           // note not centering camera
        viewport.update(width, height, true);           // centering camera
        hudViewport.update(width, height, true);
        textViewport.update(width, height, true);

        // this is when it gets width, height
        ViewportUtils.debugPixelPerUnit(viewport);


        //renderer.resize(width, height);

    }

    @Override
    public void dispose() {
        renderer.dispose();
        batch.dispose();

        font.dispose();
        font20.dispose();
        //playerTexture.dispose();
        //blockTexture.dispose();
        //img.dispose();
        //backgroundTexture.dispose();
    }

    // == private methods ==
    private void renderGamePlay() {

        viewport.apply();

        // gdxdraw + tab !!!
        batch.setProjectionMatrix(camera.combined);
        batch.begin();

        // draw background
        Background background = controller.getBackground();
        batch.draw(backgroundTexture,
                background.getX(), background.getY(),
                background.getWidth(), background.getHeight());


        // draw player
//            Player player = controller.getPlayer();
//            batch.draw(playerTexture,
//                    player.getX(), player.getY(),
//                    player.getWidth(), player.getHeight()
//            );

        batch.end();

        // draw bricks
        for (Brick brick : controller.getActiveBricks()) {
            if (brick.getY() < GameConfig.WORLD_HEIGHT) {
                batch.begin();

                if(brick.isSelected()) {
                    batch.draw(
                            // draws selection...
                            //selectedPix,
                            //brickTexts.get(brick.getBrickTextureNumber()),
                            selectors.get(0),
                            //selectors are 6/80 world units bigger (3 pixels border all around)
                            brick.getX() - 0.075f, brick.getY() - 0.075f,
                            brick.getWidth()+0.15f, brick.getHeight()+0.15f
                    );
                }

                batch.draw(
                        // draws regular bricks, works ok...
                        brickTexts.get(brick.getBrickTextureNumber()),
                        brick.getX(), brick.getY(),
                        brick.getWidth(), brick.getHeight()
                );

                batch.end();

            }
        }
    }


    private void renderUi() {

        // if multiple viewports, tell GL viewport which
        hudViewport.apply();
        batch.setProjectionMatrix(hudCamera.combined);
        batch.begin();

//        String livesText = "LIVES: " + controller.getLives();       // no lowercase
//        layout.setText(font, livesText);
//
//        font.draw(batch, livesText,                     // ui.ui.fonts rendered from top left, unlike batch!
//                20,
//                GameConfig.HUD_HEIGHT - layout.height); // from top left for ui.ui.fonts


        String scoreText = "SCORE: " + controller.getScore();
        layout.setText(font, scoreText);
        font.draw(batch, scoreText,
                GameConfig.HUD_WIDTH - layout.width - 20,
                GameConfig.HUD_HEIGHT - layout.height);


        batch.end();
    }


    // NOT USED!!!
    private void renderText() {

        // if multiple viewports, tell GL viewport which
        textViewport.apply();
        batch.setProjectionMatrix(textCamera.combined);
        for(Brick brick : controller.getActiveBricks()) {
            if (brick.getY() < GameConfig.WORLD_HEIGHT) {
                batch.begin();
                font20.draw(batch, brick.getBrickText(),
                        brick.getX()*80 + 10, brick.getY()*80 + 30

                );

                batch.end();
            }
        }
    }


    private void renderDebug() {

        // multiple viewports so use main one...
        viewport.apply();
        renderer.setProjectionMatrix(camera.combined);
        renderer.begin(ShapeRenderer.ShapeType.Line);

        drawDebug();

        renderer.end();

        // includes render begin and end
        ViewportUtils.drawGrid(viewport, renderer);

    }

    // draws rectangle line used for overlap (collision) etc
    private void drawDebug() {

        //Player player = controller.getPlayer();
        //player.drawDebug(renderer);         // actually draws!

        Array<Brick> bricks = controller.getActiveBricks();

        for (Brick brick : bricks) {

            if(brick.getY() < GameConfig.WORLD_HEIGHT) {
                brick.drawDebug(renderer);
            }
        }

    }

}
