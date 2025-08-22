package com.computerjohney.char_game.util;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;


public class Ttf_font {

    BitmapFont font;

    public BitmapFont getFont() {

//       load the font
//        FileHandle fontHandle = Gdx.files.getFileHandle("fonts/freeSerif.fnt",
//                Files.FileType.Internal);
//        font = new BitmapFont(fontHandle);
//
//        font.setColor(com.badlogic.gdx.graphics.Color.DARK_GRAY);

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("Roboto/Roboto-Medium.ttf"));
        String characters = Gdx.files.internal("characters.txt").readString("UTF8");
        FreeTypeFontGenerator.setMaxTextureSize(2048);
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 20;
        parameter.color = com.badlogic.gdx.graphics.Color.DARK_GRAY;
        parameter.characters = FreeTypeFontGenerator.DEFAULT_CHARS + characters;
        font = generator.generateFont(parameter); // font size 20 pixels
        generator.dispose(); // don't forget to dispose to avoid memory leaks!

        return font;

    }
}
