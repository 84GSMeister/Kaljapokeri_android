package com.jonttu.kaljapokeri.ruudut;

import com.jonttu.kaljapokeri.grafiikat.Shader;
import com.jonttu.kaljapokeri.komponentit.Kortti;
import com.jonttu.kaljapokeri.komponentit.LopetusPohja;
import com.jonttu.kaljapokeri.komponentit.ResetNappi;
import com.jonttu.kaljapokeri.komponentit.Taulukko;
import com.jonttu.kaljapokeri.komponentit.Tausta;
import com.jonttu.kaljapokeri.komponentit.VaihtoNappi;
import com.jonttu.kaljapokeri.komponentit.VoittajaSplash;
import com.jonttu.kaljapokeri.komponentit.YläKuva;
import com.jonttu.kaljapokeri.komponentit.tekstiKomponentit.JuomaKehotusTeksti;
import com.jonttu.kaljapokeri.komponentit.tekstiKomponentit.KäsiTeksti;
import com.jonttu.kaljapokeri.komponentit.tekstiKomponentit.VoitotTeksti;
import com.jonttu.kaljapokeri.peli.Peli;

public class PeliRuutu {

    public static int ruudunLeveys = 100;
    public static int ruudunKorkeus = 100;
    private static Shader shader = new Shader();
    private static Tausta tausta = new Tausta();
    private static YläKuva yläKuva = new YläKuva();
    private static Taulukko käsiArvoTaulukko = new Taulukko("käsi_arvo_taulukko");
    private static Taulukko kaljaArvoTaulukko = new Taulukko("kalja_arvo_taulukko");
    private static Taulukko voittoTaulukko = new Taulukko("voittotaulukko");
    private static Taulukko juomaTaulukko = new Taulukko("juomataulukko");
    private static VaihtoNappi vaihtoNappi = new VaihtoNappi();
    private static ResetNappi resetNappi = new ResetNappi();
    private static VoitotTeksti pelaajanVoitotTeksti = new VoitotTeksti("pelaaja_voitot");
    private static VoitotTeksti vihollisenVoitotTeksti = new VoitotTeksti("vihollinen_voitot");
    private static VoitotTeksti pelaajanJuomatTeksti = new VoitotTeksti("pelaaja_juomat");
    private static VoitotTeksti vihollisenJuomatTeksti = new VoitotTeksti("vihollinen_juomat");
    private static LopetusPohja lopetusPohja = new LopetusPohja();
    private static VoittajaSplash voittajaTeksti = new VoittajaSplash();
    private static JuomaKehotusTeksti juomaKehotusTeksti = new JuomaKehotusTeksti();
    private static KäsiTeksti pelaajanKäsiTeksti = new KäsiTeksti("pelaaja");
    private static KäsiTeksti vihollisenKäsiTeksti = new KäsiTeksti("vihollinen");
    public static int tulostettavaJuomienMäärä = 0;
    public static void renderöi() {
        shader.bind();

        tausta.piirrä(shader);
        for (Kortti kortti : Peli.pelaajanKortit) {
            kortti.piirrä(shader);
        }
        for (Kortti kortti : Peli.vihollisenKortit) {
            kortti.piirrä(shader);
        }
        yläKuva.piirrä(shader);
        käsiArvoTaulukko.piirrä(shader);
        kaljaArvoTaulukko.piirrä(shader);
        voittoTaulukko.piirrä(shader);
        juomaTaulukko.piirrä(shader);
        lopetusPohja.piirrä(shader);
        voittajaTeksti.piirrä(shader);
        if (Peli.annaVoittajaTeksti().equals("vihollinen")) juomaKehotusTeksti.piirrä("Juo " + tulostettavaJuomienMäärä + " huikkaa!", shader);
        vaihtoNappi.piirrä(shader);
        resetNappi.piirrä(shader);
        pelaajanVoitotTeksti.piirrä("" + Peli.pelaajanVoitot, shader);
        vihollisenVoitotTeksti.piirrä("" + Peli.vihollisenVoitot, shader);
        pelaajanJuomatTeksti.piirrä("" + Peli.pelaajanJuomat, shader);
        vihollisenJuomatTeksti.piirrä("" + Peli.vihollisenJuomat, shader);
        pelaajanKäsiTeksti.piirrä(Peli.pelaajanKäsi, shader);
        vihollisenKäsiTeksti.piirrä(Peli.vihollisenKäsi, shader);

    }
}
