package org.tot.aoc;

import org.tot.aoc.grid.Point;
import org.tot.aoc.grid.StringGrid;

import java.util.List;

public class Day3 {


    public long solvePuzzle1(List<String> input) {


        var map = new StringGrid(input);

        long squareCount = 0;
        for (Point nw : map) {

            if (map.get(nw) != '#') {
                continue;
            }

            for (long x = nw.x + 1; x <= map.maxX; x++) {
                long dist = x - nw.x;
                Point ne = nw.add(dist, 0);
                Point sw = nw.add(0, dist);
                Point se = nw.add(dist, dist);

                if (
                        map.get(ne) == '#'
                        && map.get(sw) == '#'
                        && map.get(se) == '#'
                ) {
                    squareCount++;
                }

            }

        }

        return squareCount;
    }

    public long solvePuzzle2(List<String> input) {

        return 0;

    }

}