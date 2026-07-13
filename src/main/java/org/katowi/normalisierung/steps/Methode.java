package org.katowi.normalisierung.steps;

import org.katowi.normalisierung.NormalisierungsStep;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Methode extends AbstractStep implements NormalisierungsStep {

    public final static String PREFIX = "met";
    private String methodName;

    private int index = 0;

    @Override
    public NormalisierungsStep run() {


        Pattern func  = Pattern.compile("def[ ]+([a-zA-Z0-9_]+)[ ]*[(]");
        Matcher match = func.matcher(this.code);

        if(!match.find()){
            throw new RuntimeException("Prüfung gegen Code ohne methode ist noch nicht implementiert!");
        }
        String name = match.group(1);

        String regex = "\\b" + name + "\\b";
        this.setMethodName(Methode.PREFIX+this.getIndex());
        this.code  = this.code.replaceAll(regex, this.methodName);
        return this;
    }

    public String getMethodName() {
        return methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }


    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }
}
