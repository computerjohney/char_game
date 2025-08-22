package com.computerjohney.char_game.assets;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class AssetDescriptors {

    //assets to be loaded by filename and type
    // variable of aaset eg. "font = new BitmapFont" has to be same type as assetDescriptor
    // assetManager.load(AssetDescriptors.FONT);

    public static final AssetDescriptor<BitmapFont> FONT =
            new AssetDescriptor<BitmapFont>(AssetPaths.UI_FONT, BitmapFont.class);

    public static final AssetDescriptor<Texture> BACKGROUND =
            new AssetDescriptor<Texture>(AssetPaths.BACKGROUND, Texture.class);

    //AssetDescriptor<TextureAtlas> SPRITE_ATLAS = new AssetDescriptor<TextureAtlas>(Gdx.files.external("com.computerjohney.Kupu/assets/incremental.atlas"), TextureAtlas.class);

//    public  AssetDescriptor<Texture> block =
//            new AssetDescriptor<Texture>(AssetPaths.OBSTACLE, Texture.class);

//    public static final AssetDescriptor<Texture> PLAYER =
//            new AssetDescriptor<Texture>(AssetPaths.PLAYER, Texture.class);

    private AssetDescriptors() {

    }
}
