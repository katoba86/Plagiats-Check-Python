package org.katowi.normalisierung.steps;

import org.katowi.Config;
import org.katowi.normalisierung.NormalisierungsStep;

import java.util.LinkedHashMap;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Variablen extends AbstractStep implements NormalisierungsStep {


    final static String prefix = "var";

    @Override
    public NormalisierungsStep run() {

        LinkedHashMap<String, String> varMap = new LinkedHashMap<>();

        String[] zeilen = this.code.split("\n");

        //na ja... Tab etc. erkennt er nicht, aber hierfür reicht es
        Pattern func = Pattern.compile("def[ ]+[a-zA-Z0-9_]+[ ]*[(](.*?)[)]:");

            /* b = Wortgrenze, praktisch um Wörter zu finden,
                ?!= negativer "vergleichsblock". wenn 2 gleichheitszeichen, dann abbruch
             */
        Pattern var = Pattern.compile("\\b([a-zA-Z0-9_]+)[ ]*=(?!=)");

        for(String zeile: zeilen){
            Matcher varMatch = var.matcher(zeile);
            if(varMatch.find()){
                String name = varMatch.group(1);
                if(!varMap.containsKey(name)){
                    varMap.put(name, Config.VAR_PREFIX+Integer.toString(varMap.size()));
                }
            }
            Matcher defMatch = func.matcher(zeile);
            if(defMatch.find()){
                String[] vars = defMatch.group(1).split(","); // @todo und leer?
                for(String _var : vars){
                    if(!varMap.containsKey(_var)){
                        varMap.put(_var,Config.VAR_PREFIX+Integer.toString(varMap.size()));
                    }
                }
            }


            // Ersetzen...

            Set<String> keys = varMap.keySet();
            for (String key : keys) {

                String regex = "\\b" + key + "\\b";
                this.code  = this.code.replaceAll(regex, varMap.get(key));
            }

        }
        return this;
    }
}
