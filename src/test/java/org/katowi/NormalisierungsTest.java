package org.katowi;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.katowi.normalisierung.Normalisierung;
import org.katowi.normalisierung.steps.Methode;

import java.lang.reflect.Method;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NormalisierungsTest {
    Normalisierung n;
    String code;

    @BeforeEach
    void setUp() {

        this.code = Utils.loadAsset("mathe1.py");

    }


    @Test
    public void simple(){
        Normalisierung n = new Normalisierung();
        HashMap<String,String> res = n.loop(this.code);
        assertEquals(3,res.size());
        assertTrue(res.containsKey(Config.FUNC_PREFIX+"0"));
    }



}