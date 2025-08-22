package com.computerjohney.char_game.lwjgl3;

//import com.badlogic.gdx.Gdx;
//import com.badlogic.gdx.assets.AssetManager;
//import com.badlogic.gdx.assets.loaders.FileHandleResolver;
//import com.badlogic.gdx.assets.loaders.resolvers.InternalFileHandleResolver;
//import com.badlogic.gdx.graphics.g2d.BitmapFont;
//import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
//import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGeneratorLoader;
//import com.badlogic.gdx.graphics.g2d.freetype.FreetypeFontLoader;

import com.badlogic.gdx.Files;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.FrameBuffer;
import com.badlogic.gdx.math.Matrix4;
import com.computerjohney.char_game.AddText;
import com.computerjohney.char_game.util.Ttf_font;

import java.awt.AlphaComposite;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

import javax.imageio.ImageIO;

public class AddTextDesktop implements AddText {

    Pixmap pixmap;
    Ttf_font ttf_font = new Ttf_font();

    public void addText(String text, String type, String source, String destination) {


        //https://stackoverflow.com/questions/22384925/dynamic-texture-creation-with-font-using-libgdx?rq=1

        // not using ImageIO this time
        // but more native style like https://stackoverflow.com/questions/17250051/libgdx-write-text-on-texture/38132337#38132337

//        The only way (I have found) of drawing raster fonts (`.ttf`) is as follows:
//        https://stackoverflow.com/questions/17250051/libgdx-write-text-on-texture/38132337#38132337

        /**
         Question       :   libgdx write text on texture
         interpreted as :   In libgdx, how to create dynamic texture?
         Answer         :   Use a private render function to draw in a private frame buffer and convert the frame buffer to Pixmap, create Texture.
         Author  :   Jon Goodwin
         **/

        // PROBLEM with Frame buffer objects = can only convert to a texture
        // NOT pixmap, which = in mem + can convert to a file

        FrameBuffer frameBuffer;
        TextureRegion fboRegion;
        SpriteBatch spriteBatch;
        BitmapFont font;

        TextureRegion bufferTextureRegion;
        Texture texture;
        OrthographicCamera cam;


        cam=new OrthographicCamera(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        cam.setToOrtho(false);

        spriteBatch=new SpriteBatch();
        texture=new Texture(source);
        // load the font
        font = ttf_font.getFont();

        int w=texture.getWidth();
        int h=texture.getHeight();

        frameBuffer=new FrameBuffer(Pixmap.Format.RGBA8888, texture.getWidth(),  texture.getHeight(),false) ;
        //fboRegion = new TextureRegion(frameBuffer.getColorBufferTexture(), texture.getWidth(), texture.getHeight());
        //fboRegion.flip(false, true); // FBO uses lower left, TextureRegion uses
        //projection.setToOrtho2D(0, 0, atlas.getWidth(), atlas.getHeight());


        frameBuffer.begin();

        Gdx.gl.glClearColor(0f,0f,0f,0f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        Matrix4 normalProjection = new Matrix4().setToOrtho2D(0, 0, texture.getWidth(),  texture.getHeight());
        spriteBatch.setProjectionMatrix(normalProjection);


        spriteBatch.begin();
        spriteBatch.draw(texture,0,0);
        font.draw(spriteBatch,text,15,20);
        spriteBatch.end();

        //bufferTextureRegion =new TextureRegion(frameBuffer.getColorBufferTexture(),0,0,frameBuffer.getWidth(),frameBuffer.getHeight());
        //bufferTextureRegion.flip(false,true);

        ByteBuffer buf;
        pixmap = new Pixmap(w, h, Pixmap.Format.RGB888);
        buf = pixmap.getPixels();
        Gdx.gl.glReadPixels(0, 0, w, h, GL20.GL_RGB, GL20.GL_UNSIGNED_BYTE, buf);

        frameBuffer.end();

        Pixmap flipped = new Pixmap(w, h, Pixmap.Format.RGB888);

        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                flipped.drawPixel(x, y, pixmap.getPixel(x , h -y -1));
            }
        }


        PixmapIO.writePNG(Gdx.files.external(destination), flipped);
    }

    public Pixmap getPixmap() {
        return pixmap;
    }


    // Alternate versions...
    //
    // this adds 1 char glyph at a time - probably too slow
    public void addText1char(String text, String type, String source, String destination) {

        Texture texture;

        // text to chars
        char[] textChars = text.toCharArray();
        Pixmap fontPixmap;


        // load the background into a pixmap
        Pixmap tile = new Pixmap(Gdx.files.getFileHandle(
                source, Files.FileType.Internal));

        // load the font
        FileHandle fontHandle = Gdx.files.getFileHandle("fonts/freeSerif.fnt",
                Files.FileType.Internal);
        BitmapFont font = new BitmapFont(fontHandle);

        font.setColor(Color.DARK_GRAY);

        // get the glypth info
        BitmapFont.BitmapFontData data = font.getData();
        //Pixmap fontPixmap = new Pixmap(Gdx.files.external(data.imagePaths[0]));
        fontPixmap = new Pixmap(Gdx.files.internal(data.imagePaths[0]));


        //  Glyph glyph = data.getGlyph(getLetterToDraw().charAt(0));
        //  BitmapFont.Glyph getGlyph(char ch).
        BitmapFont.Glyph glyph = data.getGlyph(textChars[0]);

        // draw the character onto our base pixmap
        // need source.width and height

        tile.drawPixmap(fontPixmap, (tile.getWidth() - glyph.width) / 2, (tile.getHeight() - glyph.height) / 2,
                glyph.srcX, glyph.srcY, glyph.width, glyph.height);

        // save this as a new texture
        //texture = new Texture(tile);
        // Better save pixmap to file???
        FileHandle pngHandle = Gdx.files.getFileHandle("test.png",
                Files.FileType.External);
        PixmapIO.writePNG(pngHandle, tile);

//        try (OutputStream out = new FileOutputStream(OUTPUT_FILE)) {
//            out.write(bytes);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }

    }


//    // doesn't work for Android
//    public void addTextJavaIO(String text, String type, String source, String destination) {
//
//        //AssetManager manager = new AssetManager();
//
//        //Font font24;
//        Font font;
//        BufferedImage image;
//        File sourcefile = new File(source);
//        BufferedImage watermarked;
//        Graphics2D w;
//        FileInputStream fis;
//
//        try {
//            image = ImageIO.read(sourcefile);
//            // determine image type and handle correct transparency
//            int imageType = "png".equalsIgnoreCase(type) ? BufferedImage.TYPE_INT_ARGB : BufferedImage.TYPE_INT_RGB;
//            watermarked = new BufferedImage(image.getWidth(), image.getHeight(), imageType);
//            // initializes necessary graphic properties
//            w = (Graphics2D) watermarked.getGraphics();
//            w.drawImage(image, 0, 0, null);
//            AlphaComposite alphaChannel = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f);
//            w.setComposite(alphaChannel);
//            w.setColor(Color.DARK_GRAY);
//
//            fis = new FileInputStream("ui/fonts/Roboto/Roboto-Regular.ttf");
//
//            try {
//                font = Font.createFont(Font.TRUETYPE_FONT, fis);
//                font = font.deriveFont(16f);
//                w.setFont(font);
//
//            }  catch (FontFormatException e) {
//                System.err.println("A FontFormatException was caught :" + e.getMessage());
//            }
//
//
//            FontMetrics fontMetrics = w.getFontMetrics();
//            Rectangle2D rect = fontMetrics.getStringBounds(text, w);
//
//            // calculate center of the image
//            int centerX = (image.getWidth() - (int) rect.getWidth()) / 2;
//            int centerY =  image.getHeight() - 6;                              //(int)(image.getHeight() / 1.5);
//
//            // add text overlay to the image
//            w.drawString(text, centerX, centerY);
//
//
//            File destinationfile = new File(destination);
//            ImageIO.setUseCache(false);
//
//
//            ImageIO.write(watermarked, type, destinationfile);
//
//            w.dispose();
//
//        } catch (IOException e) {
//            System.err.println("An IOException was caught :" + e.getMessage());
//        }
//
//
//
//
//
//    }

    // has to be public to allow passing this implementation of interface AddText to Desktop module
    public AddTextDesktop() {}





    //        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("ui/ui.ui.fonts/Roboto/Roboto-Bold.ttf"));
//        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
//        parameter.size = 24;
//        BitmapFont font24 = generator.generateFont(parameter); // font size 24 pixels
//        generator.dispose(); // don't forget to dispose to avoid memory leaks!

//        FileHandleResolver resolver = new InternalFileHandleResolver();
//        manager.setLoader(FreeTypeFontGenerator.class, new FreeTypeFontGeneratorLoader(resolver));
//        manager.setLoader(BitmapFont.class, ".ttf", new FreetypeFontLoader(resolver));
//
//        // load to ui.ui.fonts via the generator (implicitely done by the FreetypeFontLoader).
//        // Note: you MUST specify a FreetypeFontGenerator defining the ttf font file name and the size
//        // of the font to be generated. The names of the ui.ui.fonts are arbitrary and are not pointingmanager = new AssetManager();
//        //
//        ////        img = new Texture("block48.png");
//        //        blockTexture = new Texture("gameplay/block48x240.png");
//        ////
//        // to a file on disk (but must end with the font's file format '.ttf')!
//        FreetypeFontLoader.FreeTypeFontLoaderParameter size1Params = new FreetypeFontLoader.FreeTypeFontLoaderParameter();
//        size1Params.fontFileName = "ui/ui.ui.fonts/Roboto/Roboto-Black.ttf";
//        size1Params.fontParameters.size = 24;
//        size1Params.fontParameters.color = com.badlogic.gdx.graphics.Color.DARK_GRAY;
//        manager.load("size24.ttf", BitmapFont.class, size1Params);
//
//        FreetypeFontLoader.FreeTypeFontLoaderParameter size2Params = new FreetypeFontLoader.FreeTypeFontLoaderParameter();
//        size2Params.fontFileName = "ui/ui.ui.fonts/Roboto/Roboto-Black.ttf";
//        size2Params.fontParameters.size = 10;
//        size2Params.fontParameters.color = com.badlogic.gdx.graphics.Color.DARK_GRAY;
//        manager.load("size10.ttf", BitmapFont.class, size2Params);

    //w.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));

}
