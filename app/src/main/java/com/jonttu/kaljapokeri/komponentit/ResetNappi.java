package com.jonttu.kaljapokeri.komponentit;

import com.jonttu.kaljapokeri.assets.Assets;
import com.jonttu.kaljapokeri.grafiikat.Shader;
import com.jonttu.kaljapokeri.peli.Peli;

public class ResetNappi extends Komponentti {

    public ResetNappi() {
        super.matrixScaleX = 0.8f;
        super.matrixScaleY = 0.08f;
        super.matrixOffsetX = 0;
        super.matrixOffsetY = -0.5f;
        super.tekstuuri = Assets.uudelleenNappiTekstuuri;
        super.väri = new float[] {0.8f, 0f, 0.8f, 1f};
    }

    @Override
    public void piirrä(Shader shader) {
        if (Peli.pelinTila == Peli.PelinTila.VALMIS) super.piirrä(shader);
    }
}
