package org.katowi;

public class PlagiatErgebnis {

    private final double m1vonM2;
    private final double m2vonM1;


    public PlagiatErgebnis(double methods1VonMethods2, double methods2VonMethods1) {
        this.m1vonM2 = methods1VonMethods2;
        this.m2vonM1 = methods2VonMethods1;
    }

    public double getM1vonM2() {
        return this.m1vonM2;
    }

    public double getMethods2VonMethods1() {
        return this.m2vonM1;
    }

    @Override
    public String toString() {
        return String.format(
                "f ist zu %.1f%% ein Plagiat von g%n"
                        + "g ist zu %.1f%% ein Plagiat von f",
                this.m1vonM2 * 100, this.m2vonM1 * 100);
    }
}
