package org.katowi;

public class Levenshtein {



    private Levenshtein(){

    }


    public static int run(String compare1, String compare2){
        int l1 = compare1.length();
        int l2 = compare2.length();

        int[][] table = new int[l1+1][l2+1];

        for (int i = 0; i <= l1; i++) {
            for (int j = 0; j <= l2; j++) {
                if (i == 0) {
                    table[i][j] = j; //epsilon-Zählung
                } else if (j == 0) {
                    table[i][j] = i; // Epsilon-Zählung
                } else {

                    if (compare1.charAt(i-1) == compare2.charAt(j-1)) {
                        table[i][j] = table[i-1][j-1];          // Zeichen gleich, reine Übernahme!
                    } else {
                        int ersetzen  = table[i-1][j-1] ; //Dreiecksbildung
                        int loeschen  = table[i-1][j];
                        int einfuegen = table[i][j-1];
                        table[i][j] = Math.min(ersetzen, Math.min(loeschen, einfuegen)) +1; // Kosten: 1;
                    }
                }
            }
        }
        return table[l1][l2];
    }

}
