package org.tot.aoc;

import org.tot.aoc.grid.Point;
import org.tot.aoc.grid.Vector;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class Day7 {

    private static final Pattern EXACT_REGEX;
    private static final Pattern OFFSET_REGEX;
    private static final Pattern BETWEEN_REGEX;

    static {
        EXACT_REGEX = Pattern.compile("^([A-Z]+)\\s+is\\sat\\s(\\d+),(\\d+)");
        OFFSET_REGEX = Pattern.compile("^([A-Z]+)\\s+is\\s([+\\-\\d]+),([+\\-\\d]+)\\sfrom\\s([A-Z]+)");
        BETWEEN_REGEX = Pattern.compile("^([A-Z]+)\\s+is between\\s([A-Z]+)\\sand\\s([A-Z]+)");
    }

    protected class LocationInstruction {

        enum Mode {
            EXACT,
            OFFSET,
            BETWEEN
        }

        String def;
        String id;
        Mode mode;

        private Point coord;
        private Vector offset;
        private String id1;
        private String id2;

        LocationInstruction(String def) {
            this.def = def;
            var matcher = EXACT_REGEX.matcher(def);
            if (matcher.find()) {
                mode = Mode.EXACT;
                id = matcher.group(1);
                coord = Point.at(
                        Long.parseLong(matcher.group(2)),
                        Long.parseLong(matcher.group(3))
                );
                return;
            }


            matcher = OFFSET_REGEX.matcher(def);
            if (matcher.find()) {
                mode = Mode.OFFSET;
                id = matcher.group(1);
                offset = new Vector(
                        Long.parseLong(matcher.group(2)),
                        Long.parseLong(matcher.group(3))
                );
                id1 = matcher.group(4);
                return;
            }

            matcher = BETWEEN_REGEX.matcher(def);
            if (matcher.find()) {
                mode = Mode.BETWEEN;
                id = matcher.group(1);
                id1 = matcher.group(2);
                id2 = matcher.group(3);
            }


        }

        @Override
        public String toString() {
            return def;
        }

        public Point getCoord() {
            switch (mode) {
                case EXACT -> {
                    return coord;
                }
                case OFFSET -> {
                    var otherInstr = instructionMap.get(id1);
                    var otherCoord = otherInstr.getCoord();
                    return otherCoord.add(offset);
                }
                case BETWEEN -> {
                    var i1 = instructionMap.get(id1);
                    var i2 = instructionMap.get(id2);

                    var p1 = i1.getCoord();
                    var p2 = i2.getCoord();

                    long dx = (p2.x - p1.x) / 2;
                    long dy = (p2.y - p1.y) / 2;

                    return p1.add(dx, dy);
                }
                default -> throw new IllegalStateException();
            }
        }

    }

    protected Map<String, LocationInstruction> instructionMap = new HashMap<>();

    private void loadInstructions(List<String> input) {
        instructionMap.clear();
        for (String def : input) {
            var instruction = new LocationInstruction(def);
            instructionMap.put(instruction.id, instruction);
        }
    }

    public String solvePuzzle1(List<String> input) {

        loadInstructions(input);

        var shovel = instructionMap.get("SHOVEL");

        return shovel.getCoord().toString();
    }

    public long solvePuzzle2(List<String> input) {

        return 0;

    }

}