package com.jonttu.kaljapokeri.peli;

import com.jonttu.kaljapokeri.komponentit.Kortti;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Järjestäminen {

    /**
     * [Lainattua koodia]
     * Järjestää kokonaislukutaulukon alkiot esiintyvyyden mukaiseen järjestykseen suurimmasta arvosta alkaen.
     * @param arr alkuperäinen taulukko
     * @return järjestetty taulukko
     */
    protected static Integer[] sortByCounting(Integer[] arr) {
        Map<Integer, Long> countMap = Arrays.stream(arr)
                .collect(Collectors.groupingBy(Integer::intValue, Collectors.counting()))
                .entrySet().stream()
                .sorted((e1, e2) -> e1.getValue().compareTo(e2.getValue()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (oldV, newV) -> oldV, LinkedHashMap::new));
        Integer[] newArr = new Integer[arr.length];
        int i = 0;
        for (Map.Entry<Integer, Long> entry : countMap.entrySet()) {
            Arrays.fill(newArr, i, i += entry.getValue().intValue(), entry.getKey());
        }
        Collections.reverse(Arrays.asList(newArr));
        return newArr;
    }

    /**
     * [Lainattua koodia]
     * Tällä mallinnetaan "botin" tekemää korttivalintaa.
     * Tämä on vielä puutteellinen, sillä ei osaa esimerkiksi säilyttää täyskättä
     * (mikä pokerissa olisi huomattavasti järkevämpi siirto),
     * vaan heittää parin pois, koska 3 > 2.
     * @param kortit lista, josta esiintyvyys tarkistetaan
     * @return taulukko, jossa on valittu kaikki paitsi eniten esiintyvän arvon mukaiset kortit
     */
    protected static boolean[] mostFreqEle(ArrayList<Kortti> kortit) {
        boolean[] valitut = new boolean[5];
        int n = kortit.size(), maxcount = 0;
        int res = 0;
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (kortit.get(i).annaArvo() == kortit.get(j).annaArvo())
                    count++;
            }

            // If count is greater or if count
            // is same but value is bigger.
            if (count > maxcount || (count == maxcount && kortit.get(i).annaArvo() > res)) {
                maxcount = count;
                res = kortit.get(i).annaArvo();
            }
        }
        if (maxcount == 1) return valitut;
        for (int i = 0; i < kortit.size(); i++) {
            if (kortit.get(i).annaArvo() == res) {
                valitut[i] = true;
            }
        }
        return valitut;
    }
}
