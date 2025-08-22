package com.computerjohney.char_game.android;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;

import com.badlogic.gdx.backends.android.AndroidApplication;
import com.badlogic.gdx.backends.android.AndroidApplicationConfiguration;
import com.computerjohney.char_game.Kupu;
import com.computerjohney.char_game.Main_Original;

import static java.lang.Boolean.FALSE;

//import android.support.v4;

/** Launches the Android application. */
public class AndroidLauncher extends AndroidApplication {

    //private static final Logger log = new Logger(GameController.class.getName(), Logger.DEBUG);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidApplicationConfiguration configuration = new AndroidApplicationConfiguration();

        configuration.useImmersiveMode = true; // Recommended, but not required.


//        Context context = this.getApplicationContext();
//        int targetSdkVersion;
//        boolean result = FALSE;
//        String permission = Manifest.permission.WRITE_EXTERNAL_STORAGE;
//
//
////        int check = ActivityCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE);
////        if (check == PackageManager.PERMISSION_GRANTED) {
////            //Do something
////        } else {
////            requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},1024);
////        }
//
//
//        try {
//            final PackageInfo info = context.getPackageManager().getPackageInfo(
//                    context.getPackageName(), 0);
//            targetSdkVersion = info.applicationInfo.targetSdkVersion;
//
//
//            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
//
//                requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},1024);
//
//                if (targetSdkVersion >= Build.VERSION_CODES.M) {
//                    // targetSdkVersion >= Android M, we can
//                    // use Context#checkSelfPermission
//                    result = context.checkSelfPermission(permission)
//                            == PackageManager.PERMISSION_GRANTED;
//
//
//                } else {
//                    // targetSdkVersion < Android M, we have to use PermissionChecker in android.support.v4
////                    result = PermissionChecker.checkSelfPermission(context, permission)
////                            == PermissionChecker.PERMISSION_GRANTED;
//                }
//            }
//
//        } catch (PackageManager.NameNotFoundException e) {
//            e.printStackTrace();
//        }
//
////        if(result) {
////            //log.debug(" RESULT OF PackageManager.PERMISSION_GRANTED: OK" );
////        } else {
////            //log.debug(" RESULT OF PackageManager.PERMISSION_GRANTED: NOT GRANTED ie POSSIBLY BAD");
////        }

        //initialize(new Main_Original(), configuration);

        initialize(new Kupu(new AddTextAndroid()), configuration);

    }

}
