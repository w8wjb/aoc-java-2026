package org.tot.aoc;

import org.junit.Assert;
import org.junit.Test;
import org.tot.helper.ResourceHelper;

import java.util.List;

public class Day4Test {

    @Test
    public void testSample1() {

        List<String> lines = ResourceHelper.loadLinesFromFile("Day4/sample1.txt");

        Day4 day = new Day4();

        long result = day.solvePuzzle1(lines);

        Assert.assertEquals(16L, result);
    }

    @Test
    public void testSolution1() {

        List<String> lines = ResourceHelper.loadLinesFromFile("Day4/input1.txt");

        Day4 day = new Day4();

        long result = day.solvePuzzle1(lines);

        Assert.assertEquals(8135L, result);
    }

    @Test
    public void testSample2() {

        List<String> lines = ResourceHelper.loadLinesFromFile("Day4/sample1.txt");

        Day4 day = new Day4();

        long result = day.solvePuzzle2(lines);

        Assert.assertEquals(12345L, result);
    }

    @Test
    public void testSolution2() {

        List<String> lines = ResourceHelper.loadLinesFromFile("Day4/input1.txt");

        Day4 day = new Day4();

        long result = day.solvePuzzle2(lines);

        Assert.assertEquals(12345L, result);
    }

}