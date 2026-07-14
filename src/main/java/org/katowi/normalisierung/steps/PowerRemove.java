package org.katowi.normalisierung.steps;

import org.katowi.Config;
import org.katowi.normalisierung.NormalisierungsStep;

public class PowerRemove extends AbstractStep implements NormalisierungsStep {
    @Override
    public NormalisierungsStep run() {

        this.setCode(
                this.getCode().replaceAll(Config.FUNC_PREFIX+"[0-9]{1,}", "")
        );
        this.setCode(
                this.getCode().replaceAll(Config.VAR_PREFIX+"[0-9]{1,}", "")
        );
        return this;
    }
}
