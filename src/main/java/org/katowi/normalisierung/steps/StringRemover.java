package org.katowi.normalisierung.steps;

import org.katowi.Config;
import org.katowi.normalisierung.NormalisierungsStep;

public class StringRemover extends AbstractStep implements NormalisierungsStep {
    @Override
    public NormalisierungsStep run() {
        //Doppelt da sonst "hallo" + name + "!" nicht funktioniert. (negation über ^)
        this.setCode(this.getCode().replaceAll("\"[^\"\\n]*\"", Config.STR_REPLACE));
        this.setCode(this.getCode().replaceAll("'[^'\\n]*'", Config.STR_REPLACE));
        return this;
    }
}
