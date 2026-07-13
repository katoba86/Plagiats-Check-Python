package org.katowi.normalisierung;

public interface NormalisierungsStep {
    NormalisierungsStep run();
    public NormalisierungsStep setCode(String code);
    public  String getCode();
}
