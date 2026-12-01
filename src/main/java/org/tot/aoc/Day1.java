package org.tot.aoc;

import java.util.*;
import java.util.stream.Collectors;

public class Day1 {

    public long solvePuzzle1(List<String> input) {

        Map<Long, Integer> containerCounts = new HashMap<>();

        for (String line : input) {
            long id = Long.parseLong(line);
            int count = containerCounts.computeIfAbsent(id, key -> 0);
            containerCounts.put(id, count + 1);
        }

        List<Map.Entry<Long, Integer>> entries = new ArrayList<>(containerCounts.entrySet());

        entries.sort(Comparator.comparingInt(Map.Entry::getValue));

        return entries
                .reversed()
                .subList(0, 3)
                .stream()
                .map(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }

    public long solvePuzzle2(List<String> input) {

        Map<Long, Integer> containerCounts = new HashMap<>();

        for (String line : input) {
            long id = Long.parseLong(line);
            int count = containerCounts.computeIfAbsent(id, key -> 0);
            containerCounts.put(id, count + 1);
        }

        List<Map.Entry<Long, Integer>> entries = new ArrayList<>(containerCounts.entrySet());

        entries.sort(Comparator.comparingInt(Map.Entry::getValue));

        return entries
                .subList(0, 3)
                .stream()
                .map(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);

    }

}