package com.jonttu.kaljapokeri.komponentit;

import com.jonttu.kaljapokeri.assets.Assets;

public class Tausta extends Komponentti {
    public Tausta() {
        super.matrixScaleX = 1f;
        super.matrixScaleY = 1f;
        super.matrixOffsetX = 0f;
        super.matrixOffsetY = 0f;
        super.tekstuuri = Assets.taustaTekstuuri;
        super.väri = new float[] {0f, 0f, 0f, 1f};
    }
}
