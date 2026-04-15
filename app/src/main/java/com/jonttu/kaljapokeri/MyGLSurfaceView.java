package com.jonttu.kaljapokeri;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.view.MotionEvent;

import com.jonttu.kaljapokeri.peli.Peli;

class MyGLSurfaceView extends GLSurfaceView {
    private final float TOUCH_SCALE_FACTOR = 180.0f / 320;
    private float previousX;
    private float previousY;

    private final MyGLRenderer renderer;

    public MyGLSurfaceView(Context context) {
        super(context);

        // Create an OpenGL ES 2.0 context
        setEGLContextClientVersion(2);
        renderer = new MyGLRenderer();
        // Set the Renderer for drawing on the GLSurfaceView
        setRenderer(renderer);
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        // MotionEvent reports input details from the touch screen
        // and other input controls. In this case, you are only
        // interested in events where the touch position changed.

        float x = e.getX();
        float y = e.getY();

        switch (e.getAction()) {
            case MotionEvent.ACTION_MOVE -> {
                float dx = x - previousX;
                float dy = y - previousY;

                // reverse direction of rotation above the mid-line
                if (y > getHeight() / 2f) {
                    dx = dx * -1;
                }

                // reverse direction of rotation to left of the mid-line
                if (x < getWidth() / 2f) {
                    dy = dy * -1;
                }
                //Peli.valitseKortti();
                requestRender();
            }
            case MotionEvent.ACTION_DOWN -> {
                switch (Peli.pelinTila) {
                    case PELAAJA_VALITSE -> {
                        // Pelaaja klikkaa korttien kohdalta (näytön alin kuudennes)
                        if (y > getHeight() * (5f/6f)) {
                            int korttiValinta;
                            if (x < getWidth() * (1f / 5f)) korttiValinta = 0;
                            else if (x < getWidth() * (2f / 5f)) korttiValinta = 1;
                            else if (x < getWidth() * (3f / 5f)) korttiValinta = 2;
                            else if (x < getWidth() * (4f / 5f)) korttiValinta = 3;
                            else korttiValinta = 4;
                            Peli.valitseKortti(korttiValinta);
                        }
                        // Pelaaja klikkaa napin kohdalta (näytön toiseksi alin kuudennes)
                        else if (y > getHeight() * (4f/6f)) {
                            Peli.kortitValittu = !Peli.kortitValittu;
                        }
                        else if (y > getHeight() * (3f/6f)) {

                        }
                        else if (y > getHeight() * (2f/6f)) {

                        }
                    }
                    case VALMIS -> {
                        if (y > getHeight() * (5f/6f)) {

                        }
                        else if (y > getHeight() * (4f/6f)) {
                            Peli.nollaaPeli();
                        }
                    }
                }
                requestRender();
            }
        }

        previousX = x;
        previousY = y;
        return true;
    }
}
