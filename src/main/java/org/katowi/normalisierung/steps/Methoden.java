package org.katowi.normalisierung.steps;

import org.katowi.normalisierung.NormalisierungsStep;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Methoden extends AbstractStep implements NormalisierungsStep {


    final static String prefix = "met";

    @Override
    public NormalisierungsStep run() {

        LinkedHashMap<String, String> defMap = new LinkedHashMap<>();

        String[] zeilen = this.code.split("\n");


        Pattern func  = Pattern.compile("def[ ]+([a-zA-Z0-9_]+)[ ]*[(]");



        for (String zeile : zeilen) {
            Matcher defMatch = func.matcher(zeile);
            if (defMatch.find()) {
                String funcName = defMatch.group(1);

                // Trägt die Funktion ein, wenn sie noch nicht existiert
                if (!defMap.containsKey(funcName)) {
                    defMap.put(funcName, Methoden.prefix + defMap.size());
                }
            }
        } // Ende der for-Schleife!


            // Ersetzen...

            Set<String> keys = defMap.keySet();
            for (String key : keys) {

                String regex = "\\b" + key + "\\b";
                this.code  = this.code.replaceAll(regex, defMap.get(key));
            }


        return this;
    }
}
