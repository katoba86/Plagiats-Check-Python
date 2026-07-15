package org.katowi;

import org.katowi.normalisierung.Normalisierung;

import java.util.Arrays;
import java.util.HashMap;

public class Benchmark {

    public static void main(String[] args) {

        Normalisierung n = new Normalisierung();
        String datei1 = Utils.loadAsset("mathe4.py");
        String datei2 = Utils.loadAsset("mathe5.py");

        System.out.println("Kopien | f = g | f*g   | Zeit (ms) | Faktor");
        System.out.println("-------+-------+-------+-----------+-------");
        double prev = 0;
        for (int kopien = 1; kopien <= 128; kopien *= 2) {
            HashMap<String, String> m1 = n.loop(duplicate(datei1, kopien));
            HashMap<String, String> m2 = n.loop(duplicate(datei2, kopien));
            long[] zeiten = new long[3];
            for (int r = 0; r < 3; r++) {
                long start = System.nanoTime();
                new PlagiCheck().doCompare(m1, m2);
                zeiten[r] = System.nanoTime() - start;
            }
            Arrays.sort(zeiten);
            double ms = zeiten[0] / 1_000_000.0;

            System.out.printf("%6d | %5d | %5d | %9.2f | %s%n",
                    kopien, m1.size(), m1.size() * m2.size(), ms,
                    prev == 0 ? "  -" : String.format("%.2f", ms / prev));
            prev = ms;
        }
    }

    private static String duplicate(String code, int k) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < k; i++) {
            sb.append(code.replaceAll("\\bdef ([a-zA-Z0-9_]+)", "def $1_" + i));
            sb.append("\n");
        }
        return sb.toString();
    }
}