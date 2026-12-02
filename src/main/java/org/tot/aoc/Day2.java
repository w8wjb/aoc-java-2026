package org.tot.aoc;

import org.apache.commons.lang3.ArrayUtils;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Day2 {

    private static final String waypointPattern = "oygbvr";

    private long distance(char from, char to) {
        int fromI = waypointPattern.indexOf(from);
        int toI = waypointPattern.indexOf(to);

        int dist = toI - fromI;
        if (dist <= 0) {
            dist += 6;
        }

        return dist;
    }

    public long solvePuzzle1(String input) {

        char[] program = ("r" + input).toCharArray();

        long result = 0;
        for (int i = 0; i < program.length - 1; i++) {
            long dist = distance(program[i], program[i+1]);
            result += dist;
        }

        return result;
    }

    public long solvePuzzle2(String input) {

        char[] program = input.toCharArray();

        int[] counts = new int[waypointPattern.length()];

        for (char c : program) {
            int i = waypointPattern.indexOf(c);
            counts[i]++;
        }

        long result = 0;
        long distLast = -1;
        for (int i = counts.length - 1; i >= 0; i--) {
            long count = counts[i];
            distLast++;
            if (count == 0) {
                continue;
            }

            result += (count * 6);
            result -= distLast;
            distLast = 0;
        }

        return result;
    }

}