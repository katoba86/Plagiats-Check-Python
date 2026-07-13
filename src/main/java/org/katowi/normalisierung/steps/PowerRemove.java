package org.katowi.normalisierung.steps;

import org.katowi.normalisierung.NormalisierungsStep;

public class PowerRemove extends AbstractStep implements NormalisierungsStep {
    @Override
    public NormalisierungsStep run() {

        this.setCode(
                this.getCode().replaceAll(Methode.PREFIX+"[0-9]{1,}", "")
        );
        this.setCode(
                this.getCode().replaceAll(Variablen.prefix+"[0-9]{1,}", "")
        );
        return this;
    }
}
