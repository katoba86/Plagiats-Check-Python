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
                    table[i][j] = j;
                } else if (j == 0) {
                    table[i][j] = i;
                }
                else {
                    int tmp =   table[i - 1][j - 1];
                    int tmp2 = Math.min(table[i - 1][j] + 1, table[i][j - 1] + 1);

                    if(compare1.charAt(i - 1) != compare2.charAt(j - 1)){
                        tmp+=1;
                    }

                    table[i][j] = Math.min(tmp,tmp2);

                }
            }
        }
        return table[l1][l2];
    }

}
