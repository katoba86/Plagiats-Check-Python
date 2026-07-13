package org.katowi.normalisierung.steps;

import org.katowi.normalisierung.NormalisierungsStep;

abstract public class AbstractStep implements NormalisierungsStep {
    String code;

    public AbstractStep(String code){
        this.setCode(code);
    }

    public AbstractStep(){

    }

    public String getCode() {
        return code;
    }

    public NormalisierungsStep setCode(String code) {
        this.code = code;
        return this;
    }
}
