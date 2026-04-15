package com.jonttu.kaljapokeri.komponentit;

import com.jonttu.kaljapokeri.assets.Assets;

public class Taulukko extends Komponentti {
    public Taulukko(String tyyppi) {
        switch (tyyppi) {
            case "käsi_arvo_taulukko" -> {
                super.matrixScaleX = 0.40f;
                super.matrixScaleY = 0.20f;
                super.matrixOffsetX = -0.55f;
                super.matrixOffsetY = 0.75f;
                super.tekstuuri = Assets.käsiArvoTaulukkoTekstuuri;
                super.väri = new float[] {0f, 0f, 0f, 1f};
            }
            case "kalja_arvo_taulukko" -> {
                super.matrixScaleX = 0.05f;
                super.matrixScaleY = 0.20f;
                super.matrixOffsetX = 0.75f;
                super.matrixOffsetY = 0.75f;
                super.tekstuuri = Assets.kaljaArvoTaulukkoTekstuuri;
                super.väri = new float[] {0f, 0f, 0f, 1f};
            }
            case "voittotaulukko" -> {
                super.matrixScaleX = 0.40f;
                super.matrixScaleY = 0.15f;
                super.matrixOffsetX = -0.55f;
                super.matrixOffsetY = 0.20f;
                super.tekstuuri = Assets.voittoTaulukkoTekstuuri;
                super.väri = new float[] {1f, 1f, 1f, 1f};
            }
            case "juomataulukko" -> {
                super.matrixScaleX = 0.40f;
                super.matrixScaleY = 0.15f;
                super.matrixOffsetX = 0.55f;
                super.matrixOffsetY = 0.20f;
                super.tekstuuri = Assets.juomaTaulukkoTekstuuri;
                super.väri = new float[] {0f, 0f, 0f, 1f};
            }
        }
    }
}
