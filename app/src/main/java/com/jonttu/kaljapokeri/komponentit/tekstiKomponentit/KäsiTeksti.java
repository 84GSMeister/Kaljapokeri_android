package com.jonttu.kaljapokeri.komponentit.tekstiKomponentit;

import android.opengl.Matrix;

import com.jonttu.kaljapokeri.assets.Assets;
import com.jonttu.kaljapokeri.grafiikat.Shader;
import com.jonttu.kaljapokeri.grafiikat.Teksti;
import com.jonttu.kaljapokeri.komponentit.Komponentti;
import com.jonttu.kaljapokeri.peli.Peli;

public class KäsiTeksti extends Komponentti {
    private Teksti teksti;
    public KäsiTeksti(String tyyppi) {
        switch (tyyppi) {
            case "pelaaja" -> {
                super.matrixScaleX = 0.5f;
                super.matrixScaleY = 0.05f;
                super.matrixOffsetX = 0;
                super.matrixOffsetY = -0.65f;
                this.teksti = new Teksti("P: ", 250, 40);
                super.väri = new float[] {0.5f, 0.5f, 0.5f, 1f};
            }
            case "vihollinen" -> {
                super.matrixScaleX = 0.5f;
                super.matrixScaleY = 0.05f;
                super.matrixOffsetX = 0;
                super.matrixOffsetY = -0.35f;
                this.teksti = new Teksti("V: ", 250, 40);
                super.väri = new float[] {0.5f, 0.5f, 0.5f, 1f};
            }
        }
    }

    public void piirrä(Shader shader) {
        if (Peli.pelinTila == Peli.PelinTila.VALMIS) {
            float[] sijaintiMatriisi = new float[16];
            Matrix.setIdentityM(sijaintiMatriisi, 0);
            Matrix.translateM(sijaintiMatriisi, 0, matrixOffsetX, matrixOffsetY, 0);
            Matrix.scaleM(sijaintiMatriisi, 0, matrixScaleX, matrixScaleY, 1);
            shader.setLocation(sijaintiMatriisi);
            shader.setColor(väri);
            shader.setSampler(0);
            teksti.bind(0);
            Assets.annaNeliöModel().draw();
        }
    }

    public void piirrä(String uusiTeksti, Shader shader) {
        if (Peli.pelinTila == Peli.PelinTila.VALMIS) {
            float[] sijaintiMatriisi = new float[16];
            Matrix.setIdentityM(sijaintiMatriisi, 0);
            Matrix.translateM(sijaintiMatriisi, 0, matrixOffsetX, matrixOffsetY, 0);
            Matrix.scaleM(sijaintiMatriisi, 0, matrixScaleX, matrixScaleY, 1);
            shader.setLocation(sijaintiMatriisi);
            shader.setColor(väri);
            shader.setSampler(0);
            teksti.päivitäTeksti(uusiTeksti);
            teksti.bind(0);
            Assets.annaNeliöModel().draw();
        }
    }
}
