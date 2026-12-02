package org.tot.aoc;

import org.junit.Assert;
import org.junit.Test;
import org.tot.helper.ResourceHelper;

import java.util.List;

public class Day2Test {

    @Test
    public void testSample1A() {

        Day2 day = new Day2();

        long result = day.solvePuzzle1("obbvb");

        Assert.assertEquals(16L, result);
    }

    @Test
    public void testSample1B() {

        Day2 day = new Day2();

        long result = day.solvePuzzle1("roygbv");

        Assert.assertEquals(11L, result);
    }

    @Test
    public void testSample1C() {

        Day2 day = new Day2();

        long result = day.solvePuzzle1("vbgyor");

        Assert.assertEquals(30L, result);
    }

    @Test
    public void testSample1D() {

        Day2 day = new Day2();

        long result = day.solvePuzzle1("vvvvvv");

        Assert.assertEquals(35L, result);
    }

    @Test
    public void testSolution1() {

        List<String> lines = ResourceHelper.loadLinesFromFile("Day2/input1.txt");

        Day2 day = new Day2();

        long result = day.solvePuzzle1(lines.getFirst());

        Assert.assertEquals(3625L, result);
    }

    @Test
    public void testSample2A() {

        Day2 day = new Day2();

        long result = day.solvePuzzle2("rybryb");

        Assert.assertEquals(32L, result);
    }

    @Test
    public void testSample2B() {

        Day2 day = new Day2();

        long result = day.solvePuzzle2("vrvbvg");

        Assert.assertEquals(33L, result);
    }

    @Test
    public void testSample2C() {

        Day2 day = new Day2();

        long result = day.solvePuzzle2("groovyyoyo");

        Assert.assertEquals(55L, result);
    }

    @Test
    public void testSample2D() {

        Day2 day = new Day2();

        long result = day.solvePuzzle2("roygbvroygbvroygbv");

        Assert.assertEquals(103L, result);
    }


    @Test
    public void testSolution2() {

        List<String> lines = ResourceHelper.loadLinesFromFile("Day2/input1.txt");

        Day2 day = new Day2();

        long result = day.solvePuzzle2(lines.getFirst());

        Assert.assertEquals(6007L, result);
    }

}