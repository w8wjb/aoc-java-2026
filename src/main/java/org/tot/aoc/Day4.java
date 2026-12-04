package org.tot.aoc;

import java.util.*;

public class Day4 {


    private boolean matchesBarcode(String barcode, String instructions) {


        for (int i = 0; i < barcode.length(); i++) {
            char a = barcode.charAt(i);
            if (a == '?') continue;

            int j = (i % instructions.length());

            char b = instructions.charAt(j);
            if (b == '?') continue;

            if (b != a) {
                return false;
            }

        }

        return true;
    }

    private boolean matchesBarcode(String barcode, int patternLength) {


        for (int i = patternLength; i < barcode.length(); i++) {
            char a = barcode.charAt(i);
            if (a == '?') continue;

            int j = (i % patternLength);

            char b = barcode.charAt(j);
            if (b == '?') continue;
            ;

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
            result += instructions.length();
        }

        return result;
    }


    private boolean checkSequence(String barcode, int instructionCount) {


        char[] pattern = barcode.substring(0, instructionCount).toCharArray();

        for (int i = instructionCount; i < barcode.length(); i += instructionCount) {

            int seqEnd = Math.min(barcode.length(), i + instructionCount);

            for (int j = i; j < seqEnd; j++) {

                int instrIndex = j % instructionCount;
                char instr = pattern[instrIndex];

                char check = barcode.charAt(j);

                if (instr == '?') {
                    pattern[instrIndex] = check;
                    continue;
                }

                if (check == '?') {
                    continue;
                }

                if (instr != check) {
                    return false;
                }
            }
        }

        return true;
    }

    public long solvePuzzle2(List<String> input) {

        String barcode = String.join("", input);

        for (int count = 1; count < barcode.length(); count++) {
            if (checkSequence(barcode, count)) {
                return count;
            }
        }

        return 0;

    }

}