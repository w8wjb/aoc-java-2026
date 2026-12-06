package org.tot.aoc;

import java.util.*;

public class Day6 {



    Map<Integer, Set<Integer>> parseInput(List<String> input) {

        Map<Integer, Set<Integer>> lights = new HashMap<>();

        for (String line : input) {
            var tokenizer = new StringTokenizer(line, "-,");
            Integer left = Integer.parseInt(tokenizer.nextToken());

            while (tokenizer.hasMoreTokens()) {
                Integer right = Integer.parseInt(tokenizer.nextToken());
                lights.computeIfAbsent(left, key -> new HashSet<>()).add(right);
                lights.computeIfAbsent(right, key -> new HashSet<>()).add(left);
            }
        }


        return lights;
    }

    public long solvePuzzle1(List<String> input) {


        var lights = parseInput(input);

        Set<Integer> remainingLights = new HashSet<>(lights.keySet());
        Set<Integer> eliminate = new HashSet<>();

        // First pass.
        for (var entry : lights.entrySet()) {
            if (entry.getValue().size() < 4) {
                eliminate.add(entry.getKey());
            }
        }


        while (remainingLights.size() > 1) {
            Set<Integer> nextEliminate = new HashSet<>();

            for (Integer lightId : eliminate) {
                nextEliminate.addAll(lights.get(lightId));
                remainingLights.remove(lightId);
            }

            eliminate = nextEliminate;
        }

        return remainingLights.stream().findFirst().orElseGet(() -> -1);
    }

    public long solvePuzzle2(List<String> input) {

        return 0;

    }

}