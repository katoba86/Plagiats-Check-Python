package org.katowi.normalisierung;

import org.katowi.normalisierung.steps.Kommentare;
import org.katowi.normalisierung.steps.Methoden;
import org.katowi.normalisierung.steps.Variablen;
import org.katowi.normalisierung.steps.WhiteSpace;

import java.util.ArrayList;

public class Normalisierung {


    private String code;

    private final ArrayList<NormalisierungsStep> steps = new ArrayList<>();



    public Normalisierung(){
        this.steps.add( new Kommentare());
        this.steps.add( new Methoden());
        this.steps.add( new Variablen());
        this.steps.add( new WhiteSpace());
    }

    public String loop(){
        String code = this.code;
        for(NormalisierungsStep step : this.steps){
            code = step.setCode(code).run().getCode();
        }
        return code;
    }


    public void clearSteps(){
        this.steps.clear();
    }

    public void addStep(NormalisierungsStep step) {
        this.steps.add(step);
    }

    public void setCode(String code) {
        this.code = code;
    }

}
