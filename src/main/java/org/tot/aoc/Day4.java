package org.tot.aoc;

import org.apache.commons.lang3.StringUtils;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class Day4 {


    private static final char[] colorOptions = "roygbv".toCharArray();

    private boolean matchesBarcode(String barcode, String instructions) {


        for (int i = 0; i < barcode.length(); i++) {
            char a = barcode.charAt(i);
            if (a == '?') continue;

            int j = (i % instructions.length());

            char b = instructions.charAt(j);
            if (b == '?') continue;;

            if (b != a) {
                return false;
            }

        }

        return true;
    }

    private String findInstructions(String barcode) {


        Deque<String> queue = new LinkedList<>();

        // Prime the queue
        for (char c : colorOptions) {
            queue.add(String.valueOf(c));
        }

        while (!queue.isEmpty()) {
            String maybeInstructions = queue.poll();

            if (maybeInstructions.length() > barcode.length()) {
                break;
            }

            if (matchesBarcode(barcode, maybeInstructions)) {
                return maybeInstructions;
            }

            for (char c : colorOptions) {
                queue.add(maybeInstructions + c);
            }

        }

        throw new IllegalStateException("Could not find matching instructions");

    }

    public long solvePuzzle1(List<String> input) {


        long result = 0;

        for (String barcode : input) {
            String instructions = findInstructions(barcode);
            System.out.println(instructions);
            result += instructions.length();
        }

        return result;
    }

    public long solvePuzzle2(List<String> input) {

        return 0;

    }

}