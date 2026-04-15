package com.jonttu.kaljapokeri.komponentit;

import com.jonttu.kaljapokeri.assets.Assets;
import com.jonttu.kaljapokeri.grafiikat.Shader;
import com.jonttu.kaljapokeri.grafiikat.Tekstuuri;
import com.jonttu.kaljapokeri.peli.Peli;

public class VaihtoNappi extends Komponentti {
    private Tekstuuri pidäTekstuuri;
    private Tekstuuri vaihdaTekstuuri;

    public VaihtoNappi() {
        super.matrixScaleX = 0.8f;
        super.matrixScaleY = 0.1f;
        super.matrixOffsetX = 0;
        super.matrixOffsetY = -0.5f;
        this.pidäTekstuuri = Assets.pidäNappiTekstuuri;
        this.vaihdaTekstuuri = Assets.vaihtoNappiTekstuuri;
        super.väri = new float[] {0.8f, 0f, 0.8f, 1f};
    }

    @Override
    public void piirrä(Shader shader) {
        if (Peli.pelinTila == Peli.PelinTila.PELAAJA_VALITSE) {
            if (Peli.korttejaValittu()) super.tekstuuri = vaihdaTekstuuri;
            else super.tekstuuri = pidäTekstuuri;
            super.piirrä(shader);
        }
    }
}
