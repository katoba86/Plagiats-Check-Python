package org.katowi;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LevenshteinTest {

    @Test
    void run() {
    }

    @Test
    void calculate() {
        assertEquals(0,Levenshtein.run("",""));
        assertEquals(0,Levenshtein.run("a","a"));
        assertEquals(1,Levenshtein.run("a","b"));
        assertEquals(2,Levenshtein.run("ab","c"));
        assertEquals(2,Levenshtein.run("Mauer","Maus"));
        assertEquals(2,Levenshtein.run("Brot","Boote"));
        assertEquals(2,Levenshtein.run("book","back"));
        assertEquals(4,Levenshtein.run("book",""));
        assertEquals(1,Levenshtein.run("AlgoSpiel","Algospiel"));

    }
}