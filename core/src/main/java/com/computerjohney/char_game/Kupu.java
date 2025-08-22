package com.computerjohney.char_game;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.loaders.resolvers.ExternalFileHandleResolver;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Logger;
import com.computerjohney.char_game.screen.GameScreenTestImg;
//import com.badlogic.gdx.ApplicationAdapter;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
//public class Kupu extends ApplicationAdapter {

// Game allows screens + implements ApplicationListener

    public class Kupu extends Game {

        private AssetManager assetManager;
        private AssetManager pixManager;
        private SpriteBatch batch;

        public AddText addText;

        public Kupu(AddText addText) {
            this.addText = addText;
        }


        // ONLY 1 METHOD WE NEED TO IMPLEMENT, THAT'S create()

        @Override
        public void create() {
            Gdx.app.setLogLevel(Application.LOG_DEBUG);

            assetManager = new AssetManager();
            //pixManager = new AssetManager(new LocalFileHandleResolver());
            // SHOULD USE external here...
            pixManager = new AssetManager(new ExternalFileHandleResolver());

            assetManager.getLogger().setLevel(Logger.DEBUG);
            pixManager.getLogger().setLevel(Logger.DEBUG);

            // TRY THIS 1ST!!!
            //setScreen(new GameScreenTestImg());                // <-- This is all I need to start with - call GameScreen

            // THEN...
            // passing this (Kupu.java)
            setScreen(new GameScreen(this));

            //setScreen(new LoadingScreen(this));
        }

        public void dispose() {

            assetManager.dispose();
            pixManager.dispose();
        }

        public AssetManager getAssetManager() {
            return assetManager;
        }

        public AssetManager getPixManager() {return pixManager;}

        public AddText getAddText() {
            return addText;
        }
}
