package com.jonttu.kaljapokeri;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;

import com.jonttu.kaljapokeri.assets.Assets;
import com.jonttu.kaljapokeri.media.Äänet;
import com.jonttu.kaljapokeri.peli.Peli;
import com.jonttu.kaljapokeri.ruudut.PeliRuutu;

public class MyGLRenderer implements GLSurfaceView.Renderer {



    public void onSurfaceCreated(GL10 unused, EGLConfig config) {
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f); // Set the background frame color

        Assets.createTextures();
        Peli.luoPeli();
        Äänet.toistaMusa("kaljapokeri");
    }

    public void onDrawFrame(GL10 unused) {
        // Redraw background color
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        Peli.peliLoop();
        PeliRuutu.renderöi();
    }

    public void onSurfaceChanged(GL10 unused, int width, int height) {
        GLES20.glViewport(0, 0, width, height);
        float ratio = (float) width / height;
        PeliRuutu.ruudunLeveys = width;
        PeliRuutu.ruudunKorkeus = height;
        Matrix.frustumM(Assets.projectionMatrix, 0, -ratio, ratio, -1, 1, 3, 7);
    }
}
