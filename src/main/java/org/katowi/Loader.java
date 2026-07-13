package org.katowi;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Loader {




    private static final String[] ASSET_LIST = {
            "mathe1.py",
            "mathe2.py",
            "mathe3.py",
            "mathe4.py",
            "mathe5.py",
            "faked_mathe1.py",
            "faked_mathe2.py",
    };

    public static String[] getAssetList() {
        return ASSET_LIST;
    }


    public static String loadAsset(String fileName)  {

        String path = fileName.startsWith("/") ? fileName : "/" + fileName;

        InputStream is = Loader.class.getResourceAsStream(path);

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
}
