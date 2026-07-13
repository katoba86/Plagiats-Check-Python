package org.katowi;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.katowi.normalisierung.Normalisierung;
import org.katowi.normalisierung.steps.*;

import static org.junit.jupiter.api.Assertions.*;

class FullTest {

    @BeforeEach
    void setUp(){

    }

    @Test
    void run() {

    }



    @Test
    void assetTest() {
        String test = Loader.loadAsset("mathe1.py");
        assertNotEquals("",test);
    }

    @Test
    void levenSmallTest(){
        String original = Loader.loadAsset("mathe1.py");
        String compare = Loader.loadAsset("faked_mathe1.py");
        int d1 = Levenshtein.run(original,compare);
        assertTrue(d1 > 0);


        Normalisierung n = new Normalisierung();
        n.setCode(original);
        String reducedOriginal = n.loop();
        n.setCode(compare);
        String reducedFaked = n.loop();

        System.out.println(reducedOriginal);
        System.out.println(reducedFaked);
        int d2 = Levenshtein.run(reducedOriginal,reducedFaked);
        assertEquals(0,d2);
    }

    @Test
    void levenPowerTest(){
        String original = Loader.loadAsset("mathe1.py");
        String compare = Loader.loadAsset("faked_mathe2.py");
        int d1 = Levenshtein.run(original,compare);
        assertTrue(d1 > 0);


        Normalisierung n = new Normalisierung();
        n.addStep(new PowerRemove());
        n.setCode(original);
        String reducedOriginal = n.loop();
        n.setCode(compare);
        String reducedFaked = n.loop();

        System.out.println(reducedOriginal);
        System.out.println(reducedFaked);
        int d2 = Levenshtein.run(reducedOriginal,reducedFaked);
        assertEquals(0,d2);

    }

}