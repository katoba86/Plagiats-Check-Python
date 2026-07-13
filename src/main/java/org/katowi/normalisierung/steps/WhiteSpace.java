package org.katowi.normalisierung.steps;

import org.katowi.normalisierung.NormalisierungsStep;

public class WhiteSpace extends AbstractStep implements NormalisierungsStep {
    @Override
    public NormalisierungsStep run() {

        this.setCode(
                this.getCode().replaceAll("\\s+", "")
        );
        return this;
    }
}
