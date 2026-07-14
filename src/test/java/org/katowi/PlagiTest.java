package org.katowi;



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.katowi.normalisierung.Normalisierung;

import java.util.HashMap;


import static org.junit.jupiter.api.Assertions.assertTrue;

class PlagiTest {


    String file1;
    String file2;

    @BeforeEach
    void setUp(){
        this.file1 = Utils.loadAsset("mathe1.py");
        this.file2 = Utils.loadAsset("faked_mathe2.py");
    }

    @Test
    void calculate() {

        Normalisierung n = new Normalisierung();
        HashMap<String,String> file1Methods = n.loop(this.file1);
        HashMap<String,String> file2Methods = n.loop(this.file2);

        PlagiCheck p = new PlagiCheck();
        double[][] res = p.doCompare(file1Methods,file2Methods);
        assertTrue(res.length > 0);
        assertTrue(res[0].length > 0);

        Utils.printMatrix(res,"f","g");

    }
}