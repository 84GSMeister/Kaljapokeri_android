package com.jonttu.kaljapokeri.komponentit;

import com.jonttu.kaljapokeri.assets.Assets;

/**
 * Kuva ilkeästä vinoviiksisestä gangsterista, joka haastaa sinut kaljapokeriin!
 */
public class YläKuva extends Komponentti {
    public YläKuva() {
        super.matrixScaleX = 1f;
        super.matrixScaleY = 0.5f;
        super.matrixOffsetX = 0;
        super.matrixOffsetY = 0.5f;
        super.tekstuuri = Assets.yläKuvaTekstuuri;
        super.väri = new float[] {0.5f, 0.5f, 0.5f, 1f};
    }
}
