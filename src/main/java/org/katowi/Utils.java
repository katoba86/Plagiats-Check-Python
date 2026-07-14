package org.katowi;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

public class Utils {




    private static final String[] ASSET_LIST = {
            "mathe1.py",
            "mathe2.py",
            "mathe3.py",
            "mathe4.py",
            "mathe5.py",
            "faked_mathe1.py",
            "faked_mathe2.py",
            "masked_mathe1.py",
    };

    public static String[] getAssetList() {
        return ASSET_LIST;
    }


    public static String loadAsset(String fileName)  {

        String path = fileName.startsWith("/") ? fileName : "/" + fileName;

        InputStream is = Utils.class.getResourceAsStream(path);

            if (is == null) {
                throw new IllegalArgumentException("Asset nicht gefunden: " + fileName);
            }
            try {
                return new String(is.readAllBytes());
            }catch(Exception e){
                throw new RuntimeException("Fehler beim lesen von " + fileName, e);
            }

    }

    public static String loadFile(String filename){
        try {
            // Der moderne Weg (ab Java 11) - kurz und schmerzlos
            return Files.readString(Path.of(filename));
        } catch (IOException e) {
            throw new RuntimeException("Fehler beim lesen von " + filename, e);
        }
    }

    public static void printMatrix(double[][] matrix, String rowPrefix, String colPrefix) {
        if (matrix == null || matrix.length == 0) return;


        System.out.print("     | ");
        for (int c = 0; c < matrix[0].length; c++) {
            String colHeader = colPrefix + c;
            System.out.printf("%4s ", colHeader);
        }
        System.out.println("\n-----+" + "-".repeat(matrix[0].length * 5));


        for (int r = 0; r < matrix.length; r++) {
            String rowHeader = rowPrefix + r;
            System.out.printf("%4s | ", rowHeader);

            for (int c = 0; c < matrix[r].length; c++) {
                System.out.printf("%.2f ", matrix[r][c]);
            }
            System.out.println();
        }
    }

    public static <K,V> HashMap<K,V> changeKey(HashMap<K,V> map,K existing,K replace){

        if(!map.containsKey(existing)){
            return map;
        }
        map.put(replace,map.get(existing));
        map.remove(existing);
        return map;
    };

}
