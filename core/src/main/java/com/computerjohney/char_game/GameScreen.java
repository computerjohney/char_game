package com.computerjohney.char_game;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.loaders.PixmapLoader;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.PixmapPacker;
import com.badlogic.gdx.graphics.g2d.PixmapPackerIO;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.utils.Logger;
import com.computerjohney.char_game.assets.AssetDescriptors;

import java.io.IOException;

public class GameScreen implements Screen {

    private GameController controller;
    private GameRenderer renderer;

    // this is Interface passed from Android or Desktop Environment
    private AddText addText;

    private final Kupu game;
    private final AssetManager assetManager;
    private PixmapLoader pixmapLoader;
    private AssetManager pixManager;

    //  == constants ==
    private static final Logger log = new Logger(GameController.class.getName(), Logger.DEBUG);

    private String input;
    private String output;

    PixmapPacker packer = new PixmapPacker(1024, 1024, Pixmap.Format.RGB888, 2, false);
    TextureAtlas incrementalAtlas;
    // = new TextureAtlas(Gdx.files.external
    //        ("com.computerjohney.char_game/assets/incremental.atlas"));
    PixmapPackerIO packerIO = new PixmapPackerIO();

    //private final float startPlayerX = (GameConfig.WORLD_WIDTH - GameConfig.PLAYER_SIZE) / 2f;
    //private final float startPlayerY = 1 - GameConfig.PLAYER_SIZE / 2f;

    // for testing...
    //private boolean alive = true;
    Model model = new Model();
    private String[] wordArray = model.getWordArray();

    private String text;
    private String source = "gameplay/block24x144.png";
    private String desk_dest = "com.computerjohney.char_game/assets/";
    private String android_dest = "Android/data/com.computerjohney.char_game/assets/";

    // constructor
    public GameScreen(Kupu game) {
        this.game = game;

        // this doesn't work cause the interface would be in static context!
        //this.addText = Kupu.getAddText();

        assetManager = game.getAssetManager();
        pixManager = game.getPixManager();
    }


    @Override
    public void show() {

        addText = game.getAddText();

        // create the obstacle pool
        //BrickPool bp = Pools.get(Brick.class, 20);

        String locRoot = Gdx.files.getLocalStoragePath();
        log.debug("LOCAL ROOT FOR FILES IS: " + locRoot);
        // THIS GIVES
        // LOCAL ROOT FOR FILES IS: /data/user/0/com.computerjohney.ngakupu/files/

        String extRoot = Gdx.files.getExternalStoragePath();
        log.debug("EXT ROOT FOR FILES IS: " + extRoot);
        // THIS GIVES
        // EXT ROOT FOR FILES IS: /storage/emulated/0/


        // on the fly texture packing as per
        // https://www.badlogicgames.com/wordpress/?p=2297
        // 512x512 pixel pages, RGB565 format, 2 pixels of padding, no border duplication
        //PixmapPacker packer = new PixmapPacker(1024, 1024, Pixmap.Format.RGB565, 2, false);

        for(int n=0; n < wordArray.length; n++) {

            text = wordArray[n];

            switch (Gdx.app.getType()) {

                case Desktop:

                    // overlay settings, adding text to block
                    // for indexing atlas files should end in "_xx" where x = int digit

                    //String format_n =  (n < 10 ? "0" : "") + n;

                    output = desk_dest + "gameplay/block-text" + n + ".png";
                    //output = "gameplay/block-text" + 0 + ".png";

                    boolean source_exists = Gdx.files.internal(source).exists();

                    if (!source_exists) {
                        log.debug("IO PROBLEM - can't find the internal source image!!!");
                    }


                    boolean isDirectory = Gdx.files.external("com.computerjohney.char_game/assets/gameplay").isDirectory();

                    if (!isDirectory) {
                        log.debug("IO PROBLEM - can't find the external directory for output images!!!");
                    }

                    // adding text as overlay to an image
                    input = source;
                    addText.addText(text, "png", input, output);  //text, "jpg", input, output);

                    pixManager.load(output, Texture.class);

                    break;

                case Android:
                    //
                    // Oh I didn't realise Android libraries are only available over in Android module (NOT core)
                    // need to make an interface AddText that gets implemented by Android and Desktop
                    // see addText above is passed from DesktopLauncher all the way down to here!

                    // overlay settings

                    // for indexing atlas files should end in "_xx" where x = int digit
                    //String formatted_n =  (n < 10 ? "0" : "") + n;

                    String destination = "gameplay/block-text" + n  + ".png";
                    String run_destination =  android_dest + destination;

                    boolean a_source_exists = Gdx.files.internal(source).exists();

                    if (!a_source_exists) {
                        log.debug("IO PROBLEM - can't find the internal source image!!!");
                    }

                    //String extRoot = Gdx.files.getExternalStoragePath();
                    FileHandle a_from = Gdx.files.internal(source);
                    a_from.copyTo(Gdx.files.external(android_dest + source));

                    boolean is_Directory = Gdx.files.external(android_dest + "gameplay").isDirectory();

                    if (!is_Directory) {
                        log.debug("IO PROBLEM - can't find the external directory for output images!!!");
                    }

                    input = source;
                    output = run_destination;

                    // adding text as overlay to an image
                    addText.addText(text, "png", input, output);  //text, "jpg", input, output);

                    pixManager.load(output, Texture.class);

            }  // end switch
        }  // end for loop

        //  BLOCK UNTIL
        // FINISHED LOADING ASSET textures etc...
        //
        pixManager.finishLoading();
        pixManager.clear();

        // once the atlas is no longer needed, make sure you get the final additions. This might
        // be more elaborate depending on your threading model.
        //packer.updateTextureAtlas(incrementalAtlas, Texture.TextureFilter.Linear, Texture.TextureFilter.Linear, true);
        //incrementalAtlas.dispose();

        incrementalAtlas = packer.generateTextureAtlas( Texture.TextureFilter.Linear, Texture.TextureFilter.Linear, true);

        // android or desktop...
        String path;

        if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
            path = "com.computerjohney.char_game/assets/";
        } else if (Gdx.app.getType() == Application.ApplicationType.Android) {
            path = android_dest;
        } else {
            path = "";
        }

        FileHandle[] filehandles;
        filehandles = Gdx.files.external(path + "gameplay/").list();

        for (int i=0; i < filehandles.length; i++){
            Pixmap tempPixmap = new Pixmap(Gdx.files.external(filehandles[i].toString()));
            packer.pack(filehandles[i].toString(), tempPixmap);
            tempPixmap.dispose();
        }

        FileHandle[] internalFilehandles;
        internalFilehandles = Gdx.files.internal("gameplay/").list();

        for (int i=0; i < internalFilehandles.length; i++) {
            Pixmap tempPixmap = new Pixmap(Gdx.files.internal(internalFilehandles[i].toString()));
            packer.pack(internalFilehandles[i].toString(), tempPixmap);
            tempPixmap.dispose();
        }

        packer.updateTextureAtlas(incrementalAtlas, Texture.TextureFilter.Linear, Texture.TextureFilter.Linear, true);

        // do something interesting with the resulting pages
        for (PixmapPacker.Page page : packer.getPages()) {
            // ...
            log.debug("PixmapPacker has packed a page: " + page.toString());
        }

        try {
            packerIO.save(Gdx.files.external(path + "incremental.atlas"), packer);
        } catch(IOException exception) {
            log.debug("Exception caught: pixmap packer problem saving atlas file");
        }

        packer.dispose();
        //incrementalAtlas.dispose();

        AssetDescriptor<TextureAtlas> ATLAS = new AssetDescriptor<TextureAtlas>(Gdx.files.external
                (path + "incremental.atlas"), TextureAtlas.class);
//
        // could do this but should do asset descriptors...
        //assetManager.load("")
        assetManager.load(AssetDescriptors.FONT);
        assetManager.load(AssetDescriptors.BACKGROUND);
//        assetManager.load(AssetDescriptors.OBSTACLE);
//        assetManager.load(AssetDescriptors.PLAYER);

        // WARNING
        // pixManager is an asset manager handles EXTERNAL files ONLY
        // AssetManager handles INTERNAL files (by definition in Kupu)
        pixManager.load(ATLAS);


        // KEEP BLOCKING TILL WE'RE DONE!!!
        //
        assetManager.finishLoading();
        pixManager.finishLoading();

        controller = new GameController(wordArray);
        renderer = new GameRenderer(assetManager, pixManager, controller, path);

    }  // end of show()

    @Override
    public void render(float delta) {
        // already clears screen

        controller.update(delta);
        renderer.render(delta);
    }

    @Override
    public void resize(int width, int height) {
        renderer.resize(width, height);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {
        dispose();  // when we set new screen to our game
    }

    @Override
    public void dispose() {
        renderer.dispose();
    }
}
