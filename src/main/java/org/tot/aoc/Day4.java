package org.tot.aoc;

import org.apache.commons.lang3.StringUtils;

import java.util.*;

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




        Set<String> utilizedColors = new HashSet<>();
        for (char c : barcode.toCharArray()) {
            utilizedColors.add(String.valueOf(c));
        }
        utilizedColors.remove("?");
        if (utilizedColors.isEmpty()) {
            utilizedColors.add("r");
        }

        // Prime the queue
        Deque<String> queue = new LinkedList<>(utilizedColors);

        while (!queue.isEmpty()) {
            String maybeInstructions = queue.poll();

            if (maybeInstructions.length() > barcode.length()) {
                break;
            }

            if (matchesBarcode(barcode, maybeInstructions)) {
                return maybeInstructions;
            }

            for (String c : utilizedColors) {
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