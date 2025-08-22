package com.computerjohney.char_game.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.loaders.FileHandleResolver;
import com.badlogic.gdx.assets.loaders.resolvers.InternalFileHandleResolver;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGeneratorLoader;
import com.badlogic.gdx.graphics.g2d.freetype.FreetypeFontLoader;
import com.badlogic.gdx.utils.Logger;

import static com.computerjohney.char_game.util.GdxUtils.clearScreen;

public class GameScreenTestImg implements Screen {

    private static final Logger log = new Logger(GameScreenTestImg.class.getName(), Logger.DEBUG);

    AssetManager manager;
    SpriteBatch batch;
    Texture blockTexture;

//    private final ObstacleAvoidGame game;
//    private final AssetManager assetManager;
//
//    private GameController controller;
//    private GameRenderer renderer;
//
//    public GameScreen(ObstacleAvoidGame game) {
//        this.game = game;
//        assetManager = game.getAssetManager();
//    }


    // show is like create - init resources
    @Override
    public void show() {
        log.debug("show()");

//        try {
//            addTheText();
//        } catch (IOException e) {
//            System.err.println("An IOException was caught :" + e.getMessage());
//        }

        //controller = new GameController(game);
        //renderer = new GameRenderer(game.getBatch(), assetManager, controller);

        manager = new AssetManager();

        // set the loaders for the generator and the ui.ui.fonts themselves
        FileHandleResolver resolver = new InternalFileHandleResolver();
        manager.setLoader(FreeTypeFontGenerator.class, new FreeTypeFontGeneratorLoader(resolver));
        manager.setLoader(BitmapFont.class, ".ttf", new FreetypeFontLoader(resolver));

// load to ui.ui.fonts via the generator (implicitely done by the FreetypeFontLoader).
        // Note: you MUST specify a FreetypeFontGenerator defining the ttf font file name and the size
        // of the font to be generated. The names of the ui.ui.fonts are arbitrary and are not pointingmanager = new AssetManager();
        //
        ////        img = new Texture("block48.png");
        //blockTexture = new Texture("gameplay/block48x240.png");
        blockTexture = new Texture("gameplay/block24x144.png");
        ////
        // to a file on disk (but must end with the font's file format '.ttf')!
        FreetypeFontLoader.FreeTypeFontLoaderParameter size1Params = new FreetypeFontLoader.FreeTypeFontLoaderParameter();
        size1Params.fontFileName = "Roboto/Roboto-Black.ttf";
        size1Params.fontParameters.size = 24;
        size1Params.fontParameters.color = Color.GREEN;
        manager.load("size24.ttf", BitmapFont.class, size1Params);

        FreetypeFontLoader.FreeTypeFontLoaderParameter size2Params = new FreetypeFontLoader.FreeTypeFontLoaderParameter();
        size2Params.fontFileName = "Roboto/Roboto-Black.ttf";
        size2Params.fontParameters.size = 16;
        size2Params.fontParameters.color = Color.WHITE;
        manager.load("size16.ttf", BitmapFont.class, size2Params);

        batch = new SpriteBatch();

    }

    @Override
    public void render(float delta) {

        clearScreen();

        boolean isExtAvailable = Gdx.files.isExternalStorageAvailable();
        boolean isLocAvailable = Gdx.files.isLocalStorageAvailable();
        String externale;
        String locale;
        String extRoot = Gdx.files.getExternalStoragePath();
        String locRoot = Gdx.files.getLocalStoragePath();

        if (isExtAvailable) {
            externale = extRoot;
        } else {
            externale = "";
        }

        if (isLocAvailable) {
            locale = locRoot;
        } else {
            locale = "";
        }
        if (manager.update() && manager.isLoaded("size24.ttf")) {
            batch.begin();
            batch.draw(blockTexture, 20, 0);
            // write out the locales...

            manager.get("size24.ttf", BitmapFont.class).draw(batch, externale, 210, 150);
            manager.get("size16.ttf", BitmapFont.class).draw(batch, locale, 210, 60);
            batch.end();
        }



//        controller.update(delta);
//        renderer.render(delta);
//
//        if (controller.isGameOver()) {
//            game.setScreen(new MenuScreen(game));
//        }

    }

//    public void addTheText() throws IOException {
//
//        // overlay settings
//        String text = "Monday";
//        File input = new File("gameplay/block48x240.png");
//        File output = new File("gameplay/block-text.png");
//
//        // adding text as overlay to an image
//        AddText.addText(text, "png", input, output);  //text, "jpg", input, output);
//
//    }


    @Override
    public void resize(int width, int height) {



        //renderer.resize(width, height);

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {
        log.debug("hide");
        // remember this...
        dispose();
    }

    // not called automatically!
    @Override
    public void dispose() {

        manager.dispose();
        batch.dispose();
        blockTexture.dispose();
        //renderer.dispose();

    }
}


