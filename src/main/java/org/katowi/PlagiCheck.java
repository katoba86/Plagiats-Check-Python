package org.katowi;

import org.katowi.normalisierung.Normalisierung;

import java.util.HashMap;
import java.util.Map;

public class PlagiCheck {



    private double calc(Map.Entry<String,String> entry1,Map.Entry<String,String> entry2){
        int distance = Levenshtein.run(entry1.getValue(),entry2.getValue());
        if(distance == 0){
            return 1;
        }
        int max = Math.max(entry1.getValue().length(),entry2.getValue().length());

        return   1- ((double) distance / max) ;

    }

    PlagiatErgebnis percentPlagiat(double[][] result) {

        if (result.length == 0 || result[0].length == 0) {
            return new PlagiatErgebnis(0, 0,false,false);
        }

        int zeilen  = result.length;       // Methoden aus methods1
        int spalten = result[0].length;    // Methoden aus methods2

        double summeZeilen  = 0;
        double summeSpalten = 0;

        // Richtung 1: bester Treffer je Methode aus methods1
        for (int x = 0; x < zeilen; x++) {
            double max = 0;
            for (int y = 0; y < spalten; y++) {
                max = Math.max(max, result[x][y]);
            }
            summeZeilen += max;
        }

        // Richtung 2: bester Treffer je Methode aus methods2
        for (int y = 0; y < spalten; y++) {
            double max = 0;
            for (int x = 0; x < zeilen; x++) {
                max = Math.max(max, result[x][y]);
            }
            summeSpalten += max;
        }

        // Ergebnisse berechnen
        double p1 = summeZeilen / zeilen;
        double p2 = summeSpalten / spalten;


        boolean m1Rejected =  (p1 >= Config.SCHWELLENWERT );
        boolean m2Rejected =  (p2 >= Config.SCHWELLENWERT );

        return new PlagiatErgebnis(p1, p2, m1Rejected, m2Rejected);


    }

    double[][] doCompare(HashMap<String,String> methods1,HashMap<String,String> methods2){


        double[][] matrix = new double[methods1.size()][methods2.size()];
        int x = 0;
        int y = 0;

        for(Map.Entry<String, String> entry1 : methods1.entrySet()){
            y=0;
            for(Map.Entry<String, String> entry2 : methods2.entrySet()){
                matrix[x][y] = this.calc(entry1,entry2);
                y++;
            }
            x++;
        }

        return matrix;

    }

}
