package org.katowi.normalisierung;

import org.katowi.Utils;
import org.katowi.normalisierung.steps.*;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Normalisierung {

    public record LoopResult(String code, String methodName) {};
    private boolean powerMode = false;

    public Normalisierung(){

    }
    public Normalisierung(boolean powerMode){
        this.powerMode = powerMode;
    }

    public  HashMap<String,String> loop(String code){

        //Erstmal alle Kommentare entfernen. Sollte hier ein Def auftauchen allerdings als kommentar wäre das fatal!
        String codeWithoutComments = new Kommentare(code).run().getCode();

        HashMap<String,String> codes = this.split(codeWithoutComments);
        HashMap<String,String> modCodes = new HashMap<String,String>();
        int k=0;
        for(String key : codes.keySet()){
            String val =codes.get(key); //Einzelne Methode!
            LoopResult lr = this.loopForMethod(val,k);
            modCodes.put(lr.methodName,lr.code);
            k++;
        }

        return modCodes;

    }

    public LoopResult loopForMethod(String code, int index){
        String tmp = code;
        //tmp = new Kommentare().setCode(tmp).getCode(); // haben wir schon...
        tmp = new Variablen().setCode(tmp).run().getCode();
        Methode m = new Methode();
        m.setIndex(index);
        m.setCode(tmp).run();
        tmp = m.getCode();
        tmp = new WhiteSpace().setCode(tmp).run().getCode();

        if(this.powerMode) {
            tmp  = new PowerRemove().setCode(tmp).run().getCode();
        }

        return new LoopResult(tmp,m.getMethodName());
    }




    public HashMap<String, String> split(String code) {

        LinkedHashMap<String,StringBuilder> m = new LinkedHashMap<String,StringBuilder>();




        //identisch zu Methoden.java aber wir legen die leerzeichen ([ ]*) davor...
        Pattern func  = Pattern.compile("([ ]*)def[ ]+([a-zA-Z0-9_]+)[ ]*[(]");
        String[] zeilen = code.split("\n");


        boolean inMethode = false;
        String curMethod = null;
        int offset = 0;

        for (String zeile : zeilen) {

            int curNesting = nestedLengthDetect(zeile); //am anfang wohl 0?
            boolean isEmpty = (zeile.trim().isEmpty());
            if (inMethode && !isEmpty) {

                if (curNesting <= offset) {
                    inMethode = false;
                    curMethod = null; //Reset
                }
            }

            //Wir haben KEINE METHODE und finden jetzt eine. (Standard in den Beispielen)

            Matcher matcher = func.matcher(zeile);
            if (matcher.find()) {

                offset = matcher.group(1).length(); //whitespace

                curMethod = matcher.group(2); //behalten!

                m.put(curMethod, new StringBuilder());
                inMethode = true;
            }

            if (inMethode && curMethod!=null) {
                m.get(curMethod).append(zeile).append("\n");
            }
        }

        // @todo WAS PASSIERT WENN WIR GAR KEINE METHODEN HABEN?


        // Und aus den StringBuildern wieder Strings bauen... aber nur Strings bei langen Codes ist auch fragwürdig.
        // Performant?
        HashMap<String, String> res = new HashMap<>();
        m.forEach((key, value) -> res.put(key, value.toString()));

        return res;
    }

    private static int nestedLengthDetect(String zeile) {
        //ganze zeile - ganze zeile bereinigt => einrueckung. @todo tab könnte durch leerzeichen ersetzt werden? aber das besser in einer normalisierung
        return zeile.length() - zeile.stripLeading().length();
    }
}
