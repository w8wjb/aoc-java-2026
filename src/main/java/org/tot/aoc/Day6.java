package org.tot.aoc;

import org.tot.aoc.grid.HashGrid;
import org.tot.aoc.grid.Point;
import org.tot.aoc.grid.Vector;

import java.util.*;

public class Day6 {


    static class Light {

        static Comparator<Light> adjacentEdgesComparator = Comparator
                .comparingInt(Light::getAdjacentCount);


        Integer id;
        List<Light> connections = new ArrayList<>();
        Point coord;
        boolean isCorner = false;
        boolean isEdge = false;

        Light(Integer id) {
            this.id = id;
        }

        void addConnection(Light light) {
            connections.add(light);
            isCorner = (connections.size() == 2);
            isEdge = (connections.size() < 4);
        }

        @Override
        public String toString() {
            return id.toString();
        }

        public List<Light> getDanglingConnections() {
            return connections.stream().filter(l -> l.coord == null).toList();
        }

        public int getAdjacentCount() {
            return connections.size();
        }

        Light getAdjacent() {
            var dangling = getDanglingConnections();

            if (dangling.isEmpty()) {
                return null;
            }

            return  dangling.stream().min(adjacentEdgesComparator).orElseThrow();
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


    private enum Tranform {
        IDENTITY,
        ROT90,
        ROT180,
        ROT270,
        REFLECTX,
        REFLECTY,
        REFLECTYX,
        REFELECTXY;

        Point apply(Point source) {
            switch (this) {
                case IDENTITY -> {
                    return source;
                }
                case ROT90 -> {
                    return Point.at(-source.y, source.x);
                }
                case ROT180 -> {
                    return Point.at(-source.x, -source.y);
                }
                case ROT270 -> {
                    return Point.at(source.y, -source.x);
                }
                case REFLECTX -> {
                    return Point.at(source.x, -source.y);
                }
                case REFLECTY -> {
                    return Point.at(-source.x, source.y);
                }
                case REFLECTYX -> {
                    return Point.at(source.y, source.x);
                }
                case REFELECTXY -> {
                    return Point.at(-source.y, -source.x);
                }
                default -> throw new IllegalStateException();
            }
        }

    }

    public String solvePuzzle2(List<String> input, List<Point> anchorPoints, Integer targetId) {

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
                .filter(l -> l.isCorner)
                .findFirst()
                .orElseThrow();

        corner.coord = Point.at(0, 0);

        List<Light> currentRow = new ArrayList<>();
        currentRow.add(corner);

        Light current = corner;
        while (true) {

            Light right = current.getAdjacent();
            right.coord = current.coord.add(1, 0);
            currentRow.add(right);

            if (right.isCorner) {
                break;
            }
            current = right;
        }


        while (!currentRow.isEmpty()) {
            List<Light> nextRow = new ArrayList<>();
            for (Light light : currentRow) {
                Light down = light.getAdjacent();
                if (down == null) {
                    break;
                }
                down.coord = light.coord.add(0, 1);
                nextRow.add(down);
            }
            currentRow = nextRow;
        }


        Light l1 = lights.get(1);
        Light l2 = lights.get(2);
        Light l3 = lights.get(3);
        List<Light> knownLights = List.of(l1, l2, l3);

        Light lTarget = lights.get(targetId);

        Point l1target = anchorPoints.getFirst();

        for (Tranform tranform : Tranform.values()) {

            Point transformedL1 = tranform.apply(l1.coord);
            Vector offset = l1target.subtract(transformedL1);

            List<Point> check = new ArrayList<>();
            for (Light l : knownLights) {
                check.add(tranform.apply(l.coord).add(offset));
            }

            if (check.equals(anchorPoints)) {
                return tranform.apply(lTarget.coord).add(offset).toString();
            }

        }

        return "";
    }

}