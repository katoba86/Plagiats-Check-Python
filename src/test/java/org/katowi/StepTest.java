package org.katowi;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.katowi.normalisierung.Normalisierung;
import org.katowi.normalisierung.steps.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StepTest {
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

        Kommentare k = new Kommentare();
        k.setCode("    # Berechnet die Fakultät von x rekursiv");
        k.run();
        assertEquals("    ",k.getCode());

        k.setCode("    \"\"\"Berechnet die Fakultät von x rekursiv\"\"\"");
        k.run();
        assertEquals("    ",k.getCode());
    }


    @Test
    void whitespaceTest() {
        WhiteSpace w = new WhiteSpace();
        w.setCode("def ichwillnichtmehr(n,a):\nn=1");
        w.run();
        assertEquals("defichwillnichtmehr(n,a):n=1",w.getCode());
    }
    @Test
    void StrTest() {
        StringRemover st = new StringRemover();
        st.setCode("def ichwillnichtmehr(n=\"hallo\",a):\nn=1");
        st.run();
        assertEquals("def ichwillnichtmehr(n=<STR>,a):\nn=1",st.getCode());

        st.setCode("test=\"abc\"");
        st.run();
        assertEquals("test=<STR>",st.getCode());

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
        Methode m = new Methode();
        m.setIndex(2);
        m.setCode("def ichwillnichtmehr(n,a):\nn=1");
        m.run();
        assertEquals(Config.FUNC_PREFIX+"2",m.getMethodName());
        assertEquals("def met2(n,a):\nn=1",m.getCode());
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


    }
}