package org.tot.aoc;

import org.apache.commons.lang3.ArrayUtils;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Day2 {

    private static String waypointPattern = "roygbv";

    private static Map<String, Long> distanceMap = new HashMap<>();

    static {
        char[] key = new char[2];
        for (int i = 0; i < waypointPattern.length(); i++) {
            key[0] = waypointPattern.charAt(i);
            for (int j=1; j < waypointPattern.length() + 1; j++) {
                key[1] = waypointPattern.charAt((i + j) % 6);
                distanceMap.put(String.valueOf(key), (long)j);
            }
        }
    }

    private long distanceTo(char from, char to) {
        char[] key = {from, to};
        return distanceMap.get(String.valueOf(key));
    }

    public long solvePuzzle1(String input) {

        char[] program = ("r" + input).toCharArray();

        char[] key = new char[2];
        long result = 0;
        for (int i=0; i < program.length - 1; i++) {
            System.arraycopy(program, i, key, 0, 2);
            long dist = distanceMap.get(String.valueOf(key));
            result += dist;
        }

        return result;
    }

    public long solvePuzzle2(String input) {

        char[] program = ("r" + input).toCharArray();

        outer:
        for (int i = 0; i < program.length; i++) {
            char a = program[i];
            long maxLength = 0;
            int bestSwap = i + 1;

            for (int j = i + 1; j < program.length; j++) {
                char b = program[j];
                long dist = distanceTo(program[i], program[j]);

                if (dist == 6) {
                    ArrayUtils.swap(program, i+1, j);
                    continue outer;
                } else if (dist > maxLength) {
                    maxLength = dist;
                    bestSwap = j;
                }
            }

            ArrayUtils.swap(program, i + 1, bestSwap);
        }


        return solvePuzzle1(String.valueOf(program).substring(1));

    }

}