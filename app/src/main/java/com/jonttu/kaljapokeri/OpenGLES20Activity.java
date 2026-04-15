package com.jonttu.kaljapokeri;

import android.app.Activity;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.widget.TextView;

import com.jonttu.kaljapokeri.assets.Assets;

public class OpenGLES20Activity extends Activity {

    private GLSurfaceView gLView;
    private TextView textView;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Create a GLSurfaceView instance and set it
        // as the ContentView for this Activity.
        gLView = new MyGLSurfaceView(this);
        setContentView(gLView);
        Assets.createAssets(this);
    }
}
