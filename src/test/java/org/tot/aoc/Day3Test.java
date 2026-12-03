package org.tot.aoc;

import org.junit.Assert;
import org.junit.Test;
import org.tot.helper.ResourceHelper;

import java.util.List;

public class Day3Test {

    @Test
    public void testSample1a() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample1a.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle1(lines);
        Assert.assertEquals(1L, result);
    }

    @Test
    public void testSample1b() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample1b.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle1(lines);
        Assert.assertEquals(1L, result);
    }

    @Test
    public void testSample1c() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample1c.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle1(lines);
        Assert.assertEquals(1L, result);
    }

    @Test
    public void testSample1d() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample1d.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle1(lines);
        Assert.assertEquals(1L, result);
    }

    @Test
    public void testSample1e() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample1e.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle1(lines);
        Assert.assertEquals(2L, result);
    }

    @Test
    public void testSample1f() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample1f.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle1(lines);
        Assert.assertEquals(2L, result);
    }

    @Test
    public void testSample1g() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample1g.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle1(lines);
        Assert.assertEquals(2L, result);
    }

    @Test
    public void testSample1h() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample1h.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle1(lines);
        Assert.assertEquals(2L, result);
    }

    @Test
    public void testSample1i() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample1i.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle1(lines);
        Assert.assertEquals(5L, result);
    }

    @Test
    public void testSample1j() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample1j.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle1(lines);
        Assert.assertEquals(30L, result);
    }

    @Test
    public void testSolution1() {

        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/input1.txt");

        Day3 day = new Day3();

        long result = day.solvePuzzle1(lines);

        Assert.assertEquals(331L, result);
    }

    @Test
    public void testSample2a() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample2a.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle2(lines);
        Assert.assertEquals(1L, result);
    }

    @Test
    public void testSample2b() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample2b.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle2(lines);
        Assert.assertEquals(1L, result);
    }

    @Test
    public void testSample2c() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample2c.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle2(lines);
        Assert.assertEquals(1L, result);
    }

    @Test
    public void testSample2d() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample2d.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle2(lines);
        Assert.assertEquals(1L, result);
    }

    @Test
    public void testSample2e() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample2e.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle2(lines);
        Assert.assertEquals(6L, result);
    }

    @Test
    public void testSample2f() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample2f.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle2(lines);
        Assert.assertEquals(6L, result);
    }

    @Test
    public void testSample2g() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample2g.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle2(lines);
        Assert.assertEquals(5L, result);
    }

    @Test
    public void testSample2h() {
        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/sample2h.txt");
        Day3 day = new Day3();
        long result = day.solvePuzzle2(lines);
        Assert.assertEquals(196L, result);
    }

    @Test
    public void testSolution2() {

        List<String> lines = ResourceHelper.loadLinesFromFile("Day3/input1.txt");

        Day3 day = new Day3();

        long result = day.solvePuzzle2(lines);

        Assert.assertEquals(12345L, result);
    }

}