package org.katowi;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.katowi.normalisierung.Normalisierung;
import org.katowi.normalisierung.steps.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NormalisierungsTest {
    Normalisierung n;
    @BeforeEach
    void setUp() {
         n = new Normalisierung();
    }

    @Test
    void run() {

    }

    @Test
    void kommentartest() {
        this.n.clearSteps(); //Standard Steps löschen
        this.n.addStep(new Kommentare());
        this.n.setCode("    # Berechnet die Fakultät von x rekursiv");
        assertEquals("    ",this.n.loop());

        this.n.setCode("    \"\"\"Berechnet die Fakultät von x rekursiv\"\"\"");
        assertEquals("    ",this.n.loop());
    }


    @Test
    void whitespaceTest() {
        WhiteSpace w = new WhiteSpace();
        w.setCode("def ichwillnichtmehr(n,a):\nn=1");
        w.run();
        assertEquals("defichwillnichtmehr(n,a):n=1",w.getCode());
    }


    @Test
    void PowerTest() {
        PowerRemove w = new PowerRemove();
        w.setCode("defmet0(var0):ifvar0==0:return1else:returnvar0*met0(var0-1)");
        w.run();
        assertEquals("def():if==0:return1else:return*(-1)",w.getCode());
    }

    @Test
    void methodenTest() {
        Methoden m = new Methoden();
        m.setCode("def ichwillnichtmehr(n,a):\nn=1");
        m.run();
        assertEquals("def met0(n,a):\nn=1",m.getCode());

        this.n.clearSteps(); //Standard Steps löschen
        this.n.addStep(new Methoden());
        this.n.setCode("def ichwillnichtmehr(n,a):\nn=1");
        assertEquals("def met0(n,a):\nn=1",this.n.loop());

    }

    @Test
    void variablenTest() {
        Variablen v = new Variablen();
        v.setCode("x=5");
        v.run();
        assertEquals("var0=5",v.getCode());

        v.setCode("x=5\na=2\nx=3");
        v.run();
        assertEquals("var0=5\nvar1=2\nvar0=3",v.getCode());


        v.setCode("def ichwillnichtmehr(n,a):\nn=1");
        v.run();
        assertEquals("def ichwillnichtmehr(var0,var1):\nvar0=1",v.getCode());


        this.n.clearSteps(); //Standard Steps löschen
        this.n.addStep(new Variablen());
        this.n.setCode("x=5\na=2\nx=3");
        assertEquals("var0=5\nvar1=2\nvar0=3",this.n.loop());

    }
}