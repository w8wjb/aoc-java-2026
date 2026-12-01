package org.tot.aoc;

import java.util.*;
import java.util.stream.Collectors;

public class Day1 {

    public long solvePuzzle1(List<String> input) {

        Comparator<Map.Entry<Long, Integer>> descending = Comparator.comparingInt(Map.Entry::getValue);
        return solvePuzzle(input, descending.reversed());
    }

    public long solvePuzzle2(List<String> input) {

        Comparator<Map.Entry<Long, Integer>> ascending = Comparator.comparingInt(Map.Entry::getValue);
        return solvePuzzle(input, ascending);

    }

    private long solvePuzzle(List<String> input, Comparator<Map.Entry<Long, Integer>> order) {

        Map<Long, Integer> containerCounts = new HashMap<>();

        for (String line : input) {
            long id = Long.parseLong(line);
            containerCounts.merge(id, 1, Integer::sum);
        }

        List<Map.Entry<Long, Integer>> entries = new ArrayList<>(containerCounts.entrySet());
        entries.sort(order);

        long result = 1;
        for (int i = 0; i < 3; i++) {
            result = result * entries.get(i).getKey();
        }
        return result;
    }

}