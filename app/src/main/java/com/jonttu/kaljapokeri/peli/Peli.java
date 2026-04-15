package com.jonttu.kaljapokeri.peli;

import com.jonttu.kaljapokeri.komponentit.Kortti;
import com.jonttu.kaljapokeri.media.Äänet;
import com.jonttu.kaljapokeri.ruudut.PeliRuutu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Peli {

    public static ArrayList<Kortti> pelaajanKortit = new ArrayList<>();
    public static ArrayList<Kortti> vihollisenKortit = new ArrayList<>();
    public static boolean kortitValittu = false;
    private static Random random = new Random();
    private static String voittaja = "tasapeli";
    public static int pelaajanVoitot, vihollisenVoitot;
    public static int pelaajanJuomat, vihollisenJuomat;
    public static String pelaajanKäsi = "", vihollisenKäsi = "";

    public enum PelinTila {
        PELAAJA_VALITSE,
        PELAAJA_HEITÄ,
        PELAAJA_PALAUTA,
        VIHOLLINEN_VALITSE,
        VIHOLLINEN_HEITÄ,
        VIHOLLINEN_PALAUTA,
        JÄRJESTÄ,
        KÄÄNNÄ_PIILOON,
        PALJASTA,
        KÄÄNNÄ_ESIIN,
        VALMIS;
    }
    public static PelinTila pelinTila = PelinTila.PELAAJA_VALITSE;

    public static void luoPeli() {
        pelaajanKortit.add(0, new Kortti("pelaaja1"));
        pelaajanKortit.add(1, new Kortti("pelaaja2"));
        pelaajanKortit.add(2, new Kortti("pelaaja3"));
        pelaajanKortit.add(3, new Kortti("pelaaja4"));
        pelaajanKortit.add(4, new Kortti("pelaaja5"));
        vihollisenKortit.add(0, new Kortti("vihollinen1"));
        vihollisenKortit.add(1, new Kortti("vihollinen2"));
        vihollisenKortit.add(2, new Kortti("vihollinen3"));
        vihollisenKortit.add(3, new Kortti("vihollinen4"));
        vihollisenKortit.add(4, new Kortti("vihollinen5"));
    }

    public static void peliLoop() {
        switch (pelinTila) {
            case PELAAJA_VALITSE -> {
                if (kortitValittu) {
                    pelinTila = PelinTila.PELAAJA_HEITÄ;
                    heitäKortit(true);
                }
            }
            case PELAAJA_HEITÄ -> {
                int heitetytKortit = 0;
                for (Kortti kortti : pelaajanKortit) {
                    if (kortti.sijY == kortti.kohdeY) heitetytKortit++;
                }
                if (heitetytKortit == pelaajanKortit.size()) {
                    pelinTila = PelinTila.PELAAJA_PALAUTA;
                    vaihdaKortit(true);
                    palautaKortit(true);
                }
            }
            case PELAAJA_PALAUTA -> {
                int palautetutKortit = 0;
                for (Kortti kortti : pelaajanKortit) {
                    if (kortti.sijY == kortti.kohdeY) palautetutKortit++;
                }
                if (palautetutKortit == pelaajanKortit.size()) {
                    pelinTila = PelinTila.VIHOLLINEN_VALITSE;
                }
            }
            case VIHOLLINEN_VALITSE -> {
                pelinTila = PelinTila.VIHOLLINEN_HEITÄ;
                valitseVihollisenKortit();
                heitäKortit(false);
            }
            case VIHOLLINEN_HEITÄ -> {
                int heitetytKortit = 0;
                for (Kortti kortti : vihollisenKortit) {
                    if (kortti.sijY == kortti.kohdeY) heitetytKortit++;
                }
                if (heitetytKortit == vihollisenKortit.size()) {
                    pelinTila = PelinTila.VIHOLLINEN_PALAUTA;
                    vaihdaKortit(false);
                    palautaKortit(false);
                }
            }
            case VIHOLLINEN_PALAUTA -> {
                int palautetutKortit = 0;
                for (Kortti kortti : vihollisenKortit) {
                    if (kortti.sijY == kortti.kohdeY) palautetutKortit++;
                }
                if (palautetutKortit == vihollisenKortit.size()) {
                    pelinTila = PelinTila.JÄRJESTÄ;
                    järjestäKortit();
                }
            }
            case JÄRJESTÄ -> {
                int järjestetytKortitP = 0;
                int järjestetytKortitV = 0;
                for (Kortti kortti : pelaajanKortit) {
                    if (kortti.sijX == kortti.kohdeX) järjestetytKortitP++;
                }
                for (Kortti kortti : vihollisenKortit) {
                    if (kortti.sijX == kortti.kohdeX) järjestetytKortitV++;
                }
                if (järjestetytKortitP == pelaajanKortit.size() && järjestetytKortitV == vihollisenKortit.size()) {
                    pelinTila = PelinTila.KÄÄNNÄ_PIILOON;
                    käännäKortit(false, 90);
                }
            }
            case KÄÄNNÄ_PIILOON -> {
                int käännetytKortit = 0;
                for (Kortti kortti : vihollisenKortit) {
                    if (kortti.rotY == kortti.kohdeRotY) käännetytKortit++;
                }
                if (käännetytKortit == vihollisenKortit.size()) {
                    pelinTila = PelinTila.PALJASTA;
                }
            }
            case PALJASTA -> {
                for (Kortti kortti : vihollisenKortit) {
                    kortti.paljasta();
                }
                pelinTila = PelinTila.KÄÄNNÄ_ESIIN;
                käännäKortit(false, 0);
            }
            case KÄÄNNÄ_ESIIN -> {
                int käännetytKortit = 0;
                for (Kortti kortti : vihollisenKortit) {
                    if (kortti.rotY == kortti.kohdeRotY) käännetytKortit++;
                }
                if (käännetytKortit == vihollisenKortit.size()) {
                    tarkistaVoittaja();
                    pelinTila = PelinTila.VALMIS;
                }
            }
        }
        siirräObjektitKohteeseen();
    }

    public static void nollaaPeli() {
        pelinTila = PelinTila.PELAAJA_VALITSE;
        kortitValittu = false;
        for (Kortti kortti : pelaajanKortit) {
            kortti.nollaa();
        }
        for (Kortti kortti : vihollisenKortit) {
            kortti.nollaa();
        }
    }

    /**
     * Tätä funktiota kutsutaan joka framessa kun peli on käynnissä.
     * Siirtää kaikkia objekteja nopeuden verran kohdesijaintiin.
     * Kohdesijainnit määritetään muiden funktioiden avulla pelin edetessä.
     * Jos sijainnin ja kohteen ero on pienempi kuin nopeus, siirrentään
     * objekti suoraan kohteeseen, ettei se jää värisemään edestakaisin.
     */
    private static void siirräObjektitKohteeseen() {
        float nopeus = 0.01f;
        int kääntöNopeus = 5;
        switch (pelinTila) {
            case PELAAJA_VALITSE: nopeus = 0.01f; break;
            case PELAAJA_HEITÄ, PELAAJA_PALAUTA, VIHOLLINEN_HEITÄ, VIHOLLINEN_PALAUTA: nopeus = 0.08f; break;
            case JÄRJESTÄ: nopeus = 0.02f; break;
        }
        for (Kortti kortti : pelaajanKortit) {
            if (kortti.sijY < kortti.kohdeY) kortti.sijY += nopeus;
            if (kortti.sijY > kortti.kohdeY) kortti.sijY -= nopeus;
            if (kortti.sijX < kortti.kohdeX) kortti.sijX += nopeus;
            if (kortti.sijX > kortti.kohdeX) kortti.sijX -= nopeus;
            if (Math.abs(kortti.kohdeX - kortti.sijX) < nopeus) kortti.sijX = kortti.kohdeX;
            if (Math.abs(kortti.kohdeY - kortti.sijY) < nopeus) kortti.sijY = kortti.kohdeY;
            if (kortti.rotY < kortti.kohdeRotY) kortti.rotY += kääntöNopeus;
            if (kortti.rotY > kortti.kohdeRotY) kortti.rotY -= kääntöNopeus;
            if (Math.abs(kortti.kohdeRotY - kortti.rotY) < nopeus) kortti.rotY = kortti.kohdeRotY;
        }
        for (Kortti kortti : vihollisenKortit) {
            if (kortti.sijY < kortti.kohdeY) kortti.sijY += nopeus;
            if (kortti.sijY > kortti.kohdeY) kortti.sijY -= nopeus;
            if (kortti.sijX < kortti.kohdeX) kortti.sijX += nopeus;
            if (kortti.sijX > kortti.kohdeX) kortti.sijX -= nopeus;
            if (Math.abs(kortti.kohdeX - kortti.sijX) < nopeus) kortti.sijX = kortti.kohdeX;
            if (Math.abs(kortti.kohdeY - kortti.sijY) < nopeus) kortti.sijY = kortti.kohdeY;
            if (kortti.rotY < kortti.kohdeRotY) kortti.rotY += kääntöNopeus;
            if (kortti.rotY > kortti.kohdeRotY) kortti.rotY -= kääntöNopeus;
            if (Math.abs(kortti.kohdeRotY - kortti.rotY) < nopeus) kortti.rotY = kortti.kohdeRotY;
        }
    }

    public static void valitseKortti(int valinta) {
        pelaajanKortit.get(valinta).valitse();
        if (pelaajanKortit.get(valinta).valittu()) Äänet.toistaSFX("valitse");
        else Äänet.toistaSFX("poista_valinta");
    }

    private static void valitseVihollisenKortit() {
        boolean[] valitut = Järjestäminen.mostFreqEle(vihollisenKortit);
        for (int i = 0; i < vihollisenKortit.size(); i++) {
            if (!valitut[i]) {
                vihollisenKortit.get(i).valitse();
            }
        }
    }

    public static boolean korttejaValittu() {
        for (Kortti kortti : pelaajanKortit) {
            if (kortti.valittu()) return true;
        }
        return false;
    }

    private static void heitäKortit(boolean pelaaja) {
        if (pelaaja) {
            for (int i = 0; i < pelaajanKortit.size(); i++) {
                Kortti kortti = pelaajanKortit.get(i);
                if (kortti.valittu()) kortti.kohdeY = 2f + i * 1f;
            }
        }
        else {
            for (int i = 0; i < vihollisenKortit.size(); i++) {
                Kortti kortti = vihollisenKortit.get(i);
                if (kortti.valittu()) kortti.kohdeY = 2f + i * 1f;
            }
        }
    }

    private static void vaihdaKortit(boolean pelaaja) {
        if (pelaaja) {
            for (Kortti kortti : pelaajanKortit) {
                if (kortti.valittu()) kortti.vaihdaRandom();
            }
        }
        else {
            for (Kortti kortti : vihollisenKortit) {
                if (kortti.valittu()) kortti.vaihdaRandom();
            }
        }
    }

    private static void palautaKortit(boolean pelaaja) {
        if (pelaaja) {
            for (Kortti kortti : pelaajanKortit) {
                kortti.kohdeY = 0;
            }
        }
        else {
            for (Kortti kortti : vihollisenKortit) {
                kortti.kohdeY = 0;
            }
        }
    }
    private static void käännäKortit(boolean pelaaja, int asteet) {
        if (pelaaja) {
            for (Kortti kortti : pelaajanKortit) {
                kortti.kohdeRotY = asteet;
            }
        }
        else {
            for (Kortti kortti : vihollisenKortit) {
                kortti.kohdeRotY = asteet;
            }
        }
    }

    /**
     * Aivan vitun hirveä funktio, jonka tarkoituksena on etsiä korteille niiden lopullinen sijainti näytöllä.
     * Vertaa korttien arvon perusteella järjestettyä listaa järjestämättömään ja tarkistaa,
     * montako indeksiä jokainen arvo liikkui. Laskee sitten kohde-x-koordinaatin kortille.
     */
    private static void järjestäKortit() {
        Integer[] arvotPelaaja = new Integer[pelaajanKortit.size()];
        for (int i = 0; i < arvotPelaaja.length; i++) {
            arvotPelaaja[i] = pelaajanKortit.get(i).annaArvo();
        }
        Integer[] arvotPelaajaJärjestetty = Arrays.copyOf(arvotPelaaja, arvotPelaaja.length);
        arvotPelaajaJärjestetty = Järjestäminen.sortByCounting(arvotPelaajaJärjestetty);

        Integer[] arvotVihollinen = new Integer[vihollisenKortit.size()];
        for (int i = 0; i < arvotVihollinen.length; i++) {
            arvotVihollinen[i] = vihollisenKortit.get(i).annaArvo();
        }
        Integer[] arvotVihollinenJärjestetty = Arrays.copyOf(arvotVihollinen, arvotVihollinen.length);
        arvotVihollinenJärjestetty = Järjestäminen.sortByCounting(arvotVihollinenJärjestetty);

        int index0P = Arrays.asList(arvotPelaajaJärjestetty).indexOf(arvotPelaaja[0]);
        int index1P = Arrays.asList(arvotPelaajaJärjestetty).indexOf(arvotPelaaja[1]);
        int index2P = Arrays.asList(arvotPelaajaJärjestetty).indexOf(arvotPelaaja[2]);
        int index3P = Arrays.asList(arvotPelaajaJärjestetty).indexOf(arvotPelaaja[3]);
        int index4P = Arrays.asList(arvotPelaajaJärjestetty).indexOf(arvotPelaaja[4]);

        int index0V = Arrays.asList(arvotVihollinenJärjestetty).indexOf(arvotVihollinen[0]);
        int index1V = Arrays.asList(arvotVihollinenJärjestetty).indexOf(arvotVihollinen[1]);
        int index2V = Arrays.asList(arvotVihollinenJärjestetty).indexOf(arvotVihollinen[2]);
        int index3V = Arrays.asList(arvotVihollinenJärjestetty).indexOf(arvotVihollinen[3]);
        int index4V = Arrays.asList(arvotVihollinenJärjestetty).indexOf(arvotVihollinen[4]);

        // Jos samanarvoiset kortit päätyy samaan sijaintiin keskenään, siirretään aina 1 indeksi eteenpäin jne.
        while (index1P == index0P) index1P++;
        while (index2P == index1P || index2P == index0P) index2P++;
        while (index3P == index2P || index3P == index1P || index3P == index0P) index3P++;
        while (index4P == index3P || index4P == index2P || index4P == index1P || index4P == index0P) index4P++;

        while (index1V == index0V) index1V++;
        while (index2V == index1V || index2V == index0V) index2V++;
        while (index3V == index2V || index3V == index1V || index3V == index0V) index3V++;
        while (index4V == index3V || index4V == index2V || index4V == index1V || index4V == index0V) index4V++;

        // Muutetaan absoluuttinen indeksimuutos relatiiviseksi
        int siirrettävä0P = index0P - 0;
        int siirrettävä1P = index1P - 1;
        int siirrettävä2P = index2P - 2;
        int siirrettävä3P = index3P - 3;
        int siirrettävä4P = index4P - 4;

        int siirrettävä0V = index0V - 0;
        int siirrettävä1V = index1V - 1;
        int siirrettävä2V = index2V - 2;
        int siirrettävä3V = index3V - 3;
        int siirrettävä4V = index4V - 4;

        pelaajanKortit.get(0).kohdeX = Kortti.kortinLeveys * siirrettävä0P;
        pelaajanKortit.get(1).kohdeX = Kortti.kortinLeveys * siirrettävä1P;
        pelaajanKortit.get(2).kohdeX = Kortti.kortinLeveys * siirrettävä2P;
        pelaajanKortit.get(3).kohdeX = Kortti.kortinLeveys * siirrettävä3P;
        pelaajanKortit.get(4).kohdeX = Kortti.kortinLeveys * siirrettävä4P;

        vihollisenKortit.get(0).kohdeX = Kortti.kortinLeveys * siirrettävä0V;
        vihollisenKortit.get(1).kohdeX = Kortti.kortinLeveys * siirrettävä1V;
        vihollisenKortit.get(2).kohdeX = Kortti.kortinLeveys * siirrettävä2V;
        vihollisenKortit.get(3).kohdeX = Kortti.kortinLeveys * siirrettävä3V;
        vihollisenKortit.get(4).kohdeX = Kortti.kortinLeveys * siirrettävä4V;
    }

    private static void tarkistaVoittaja() {
        pelaajanKäsi = Kädet.tarkistaKäsi(pelaajanKortit);
        vihollisenKäsi = Kädet.tarkistaKäsi(vihollisenKortit);
        if (Kädet.laskePisteet(pelaajanKortit) > Kädet.laskePisteet(vihollisenKortit)) {
            voittaja = "pelaaja";
            pelaajanVoitot++;
            vihollisenJuomat += Kädet.laskeJuomat(pelaajanKäsi);
            PeliRuutu.tulostettavaJuomienMäärä = Kädet.laskeJuomat(pelaajanKäsi);
            Äänet.toistaRandomTölkkiÄäni();
        }
        else if (Kädet.laskePisteet(pelaajanKortit) < Kädet.laskePisteet(vihollisenKortit)) {
            voittaja = "vihollinen";
            vihollisenVoitot++;
            pelaajanJuomat += Kädet.laskeJuomat(vihollisenKäsi);
            PeliRuutu.tulostettavaJuomienMäärä = Kädet.laskeJuomat(vihollisenKäsi);
        }
        else {
            voittaja = "tasapeli";
        }
    }

    public static String annaVoittajaTeksti() {
        return voittaja;
    }
}
