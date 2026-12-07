package org.tot.aoc;

import org.junit.Assert;
import org.junit.Test;
import org.tot.aoc.grid.Point;
import org.tot.helper.ResourceHelper;

import java.util.List;

public class Day6Test {

    @Test
    public void testSample1() {

        List<String> lines = ResourceHelper.loadLinesFromFile("Day6/sample1.txt");

        Day6 day = new Day6();

        long result = day.solvePuzzle1(lines);

        Assert.assertEquals(6L, result);
    }

    @Test
    public void testSolution1() {

        List<String> lines = ResourceHelper.loadLinesFromFile("Day6/input1.txt");

        Day6 day = new Day6();

        long result = day.solvePuzzle1(lines);

        Assert.assertEquals(1330L, result);
    }

    @Test
    public void testSample2() {

        List<String> lines = ResourceHelper.loadLinesFromFile("Day6/sample1.txt");

        Day6 day = new Day6();

        Point l1target = Point.at(11,20);
        Point l2target = Point.at(10,22);
        Point l3target = Point.at(12,20);
        List<Point> anchorPoints = List.of(l1target, l2target, l3target);

        String result = day.solvePuzzle2(lines, anchorPoints, 7);

        Assert.assertEquals("12,22", result);
    }

    @Test
    public void testSolution2() {

        List<String> lines = ResourceHelper.loadLinesFromFile("Day6/input1.txt");

        Day6 day = new Day6();

        Point l1target = Point.at(47,30);
        Point l2target = Point.at(29,59);
        Point l3target = Point.at(56,35);
        List<Point> anchorPoints = List.of(l1target, l2target, l3target);


        String result = day.solvePuzzle2(lines, anchorPoints, 2026);

        Assert.assertEquals("35,54", result);
    }

}