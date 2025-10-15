package com.computerjohney.char_game.android;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.FrameBuffer;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.utils.Logger;
import com.badlogic.gdx.utils.ScreenUtils;
import com.computerjohney.char_game.AddText;
import com.computerjohney.char_game.GameController;
import com.computerjohney.char_game.util.Ttf_font;

import java.nio.ByteBuffer;


public class AddTextAndroid implements AddText {

    private static final Logger log = new Logger(GameController.class.getName(), Logger.DEBUG);

    private Pixmap pixmap;

    public void addText(String text, String type, String source, String destination) {

//        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("Roboto/Roboto-Bold.ttf"));
//        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
//        parameter.size = 20;
//        parameter.color = com.badlogic.gdx.graphics.Color.DARK_GRAY;
//        font = generator.generateFont(parameter); // font size 20 pixels
//        generator.dispose(); // don't forget to dispose to avoid memory leaks!

        //https://stackoverflow.com/questions/22384925/dynamic-texture-creation-with-font-using-libgdx?rq=1

        // not using ImageIO this time
        // but more native style like...

//        The only way (I have found) of drawing raster fonts (`.ttf`) is as follows:
//        https://stackoverflow.com/questions/17250051/libgdx-write-text-on-texture/38132337#38132337

        /**
         Question       :   libgdx write text on texture
         interpreted as :   In libgdx, how to create dynamic texture?
         Answer         :   Use a private render function to draw in a private frame buffer and convert the frame buffer to Pixmap, create Texture.
         Author  :   Jon Goodwin
         **/

        // PROBLEM with Frame buffer objects = can only convert to a texture
        // NOT pixmap, which = in mem + can convert to a file so have to use like...
        // https://stackoverflow.com/questions/44767681/drawing-text-onto-a-pixmap-libgdx


        String run_text = text;

        Ttf_font ttf_font = new Ttf_font();
        BitmapFont font = ttf_font.getFont();

        Texture texture = new Texture(Gdx.files.internal(source));


//        OrthographicCamera cam;
//        cam=new OrthographicCamera(Gdx.graphics.getWidth(),Gdx.graphics.getHeight());
//        cam.setToOrtho(false);

//        Gdx.app.postRunnable(new Runnable() {
//            @Override
//            public void run() {



                SpriteBatch spriteBatch = new SpriteBatch();

                int w = texture.getWidth();
                int h = texture.getHeight();

                //Pixmap pixmap = new Pixmap(w, h, Pixmap.Format.RGB888);


                FrameBuffer frameBuffer = new FrameBuffer(Pixmap.Format.RGBA8888, texture.getWidth(),  texture.getHeight(),false) ;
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
                font.draw(spriteBatch,run_text,15,20);
                spriteBatch.end();

                //bufferTextureRegion =new TextureRegion(frameBuffer.getColorBufferTexture(),0,0,frameBuffer.getWidth(),frameBuffer.getHeight());
                //bufferTextureRegion.flip(false,true);

                // read fbo TO buf or pixmap should be here ???
                // pm = ScreenUtils.getFrameBufferPixmap(0, 0, (int) width, (int) height);//write frame buffer to Pixmap
                // Pixmap pm = ScreenUtils.getFrameBufferPixmap(0, 0,
                //            (int) LetterGrid.blockWidth, (int) LetterGrid.blockHeight);

                ByteBuffer buf;
                //Pixmap pixmap = new Pixmap(w, h, Pixmap.Format.RGB888);
                //pixmap = ScreenUtils.getFrameBufferPixmap(0, 0, (int) w, (int) h);
                pixmap = Pixmap.createFromFrameBuffer(0, 0, (int) w, (int) h);

                buf = pixmap.getPixels();
                Gdx.gl.glReadPixels(0, 0, w, h, GL20.GL_RGB, GL20.GL_UNSIGNED_BYTE, buf);



                Pixmap flipped = new Pixmap(w, h, Pixmap.Format.RGB888);

                for (int x = 0; x < w; x++) {
                    for (int y = 0; y < h; y++) {
                        flipped.drawPixel(x, y, pixmap.getPixel(x , h -y -1));
                    }
                }

                // HAVING ISSUES HERE!!!
                FileHandle fh = Gdx.files.external(destination);
                PixmapIO.writePNG(fh, flipped);

                // ???? written ????
                // external = OK !!!!

                frameBuffer.end();
                spriteBatch.dispose();
                frameBuffer.dispose();


//            }
//        });


    }

    public Pixmap getPixmap() {
        return pixmap;
    }

//  FOR RENDERING...
//        // see...
//        // https://stackoverflow.com/questions/14930463/converting-android-bitmap-to-libgdxs-texture
//
////        Gdx.app.postRunnable(new Runnable() {
////            @Override
////            public void run() {
//                Texture tex = new Texture(image.getWidth(), image.getHeight(), Pixmap.Format.RGBA8888);
//                GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex.getTextureObjectHandle());
//                GLUtils.texImage2D(GLES20.GL_TEXTURE_2D, 0, image, 0);
//                GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
//                image.recycle();
//                // now you have the texture to do whatever you want
////            }
////        });
//


//        BufferedWriter out = null;
//        try {
//
//            out = new BufferedWriter(new OutputStreamWriter(Gdx.files.external("test.png").write(false)));
//
//            //out = OutputStream(Gdx.files.local(locRoot + "image.png").write(false));
//
//            /* Write bitmap to file using JPEG or PNG and 80% quality hint for JPEG. */
//            image.compress(Bitmap.CompressFormat.PNG, 80, out);
//
//            out.flush();
//            out.close();
//
//        } catch (IOException e) {
//            System.err.println("An IOException was caught :" + e.getMessage());
//        }

//        FileHandle to = Gdx.files.local("image.png");
//        to.writeBytes(data);
//
//        OutputStream out = new OutputStream(Gdx.files.local("test.png").writeBytes(false););
//
//        try {
//            mutableBitmap.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(Gdx.files.external("test.png"));    //new FileOutputStream(file));
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        creating texture from file looks like
//
//        Texture tex = new Texture( Gdx.files.internal("path.jpg") );
//
//        Then what you should do would be to get a file using external() to retrieve FileHandle, then do whatever
//        you want with it and just save it using local(). FileHandle has methods readBytes() and writeBytes that allows you to open/save data
//
//        FileHandle from = Gdx.files.external("image.jpg");
//        byte[] data = from.readBytes();
//
//    ...
//
//        FileHandle to = Gdx.files.local("image.jpg");
//        to.writeBytes(data);
//
//        if you want to modify the image before saving it you should take a look at Pixmap and PixmapIO classes



}
