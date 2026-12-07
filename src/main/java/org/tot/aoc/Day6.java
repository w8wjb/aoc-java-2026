package org.tot.aoc;

import org.tot.aoc.grid.HashGrid;
import org.tot.aoc.grid.Point;

import java.util.*;

public class Day6 {


    class Light {

        Integer id;
        List<Light> connections = new ArrayList<>();
        Point coord;
        Light n;
        Light e;
        Light w;
        Light s;

        Light(Integer id) {
            this.id = id;
        }

        boolean isCorner() {
            return (connections.size() == 2);
        }

        boolean isEdge() {
            return (connections.size() == 3);
        }

        void addConnection(Light light) {
            connections.add(light);
        }

    }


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


    public String solvePuzzle2(List<String> input) {

        Map<Integer, Set<Integer>> lightIDMap = parseInput(input);

        Map<Integer, Light> lights = new HashMap<>();
        lightIDMap.forEach((id, connections)
                -> lights.put(id, new Light(id)));

        for (var entry : lightIDMap.entrySet()) {
            var light = lights.get(entry.getKey());
            entry.getValue()
                    .forEach(id -> light.addConnection(lights.get(id)));
        }


        var corner = lights.values().stream()
                .filter(Light::isCorner)
                .findFirst()
                .orElseThrow();


        corner.coord = Point.at(0, 0);

        Deque<Light> queue = new LinkedList<>();

        Light[] adjacent = corner.connections.toArray(new Light[2]);
        Light right = adjacent[0];
        right.coord = Point.at(1, 0);
        queue.push(right);

        Light down = adjacent[1];
        down.coord = Point.at(1, 0);

        Light rowStart = corner;

        while (!queue.isEmpty()) {

            Light currLight = queue.poll();

            if (currLight.coord.x == 0) {

                currLight.connections.sort();

                rowStart = currLight;

            } else if (currLight.coord.y == 0) {
                for (Light adjacent : currLight.connections) {
                    if (adjacent.isEdge() || adjacent.isCorner()) {
                        adjacent.coord = currLight.coord.add(1, 0);
                        queue.push(adjacent);
                    }
                }
            }

        }


        return "";
    }

}