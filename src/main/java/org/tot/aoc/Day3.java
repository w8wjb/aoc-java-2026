package org.tot.aoc;

import org.tot.aoc.grid.Point;
import org.tot.aoc.grid.StringGrid;

import java.util.List;

public class Day3 {


    private boolean isSquarePresent(StringGrid map, Point nw, Point ne) {

        long dx = ne.x - nw.x;
        long dy = ne.y - nw.y;

        if (map.get(nw) != '#') {
            return false;
        }

        if (map.get(ne) != '#') {
            return false;
        }

        Point sw = nw.add(-dy, dx);
        if (map.get(sw) != '#') {
            return false;
        }

        Point se = ne.add(-dy, dx);
        return map.get(se) == '#';
    }

    public long solvePuzzle1(List<String> input) {


        var map = new StringGrid(input);

        long squareCount = 0;
        for (Point nw : map) {

            if (map.get(nw) != '#') {
                continue;
            }

            long rowsBelow = map.maxY - nw.y;
            long xBound = Math.min(map.maxX, nw.x + rowsBelow);

            for (long x = nw.x + 1; x <= xBound; x++) {
                long dist = x - nw.x;
                Point ne = nw.add(dist, 0);

                if (isSquarePresent(map, nw, ne)) {
                    squareCount++;
                }

            }

        }

        return squareCount;
    }




    public long solvePuzzle2(List<String> input) {


        var map = new StringGrid(input);

        long squareCount = 0;
        for (Point nw : map) {

            if (map.get(nw) != '#') {
                continue;
            }

            long rowsBelow = map.maxY - nw.y;
            long xBound = Math.min(map.maxX, nw.x + rowsBelow);

            for (long x = nw.x + 1; x <= xBound; x++) {

                long dx = x - nw.x;
                long yBound = nw.y + Math.min(nw.x, rowsBelow - dx);

                for (long y = nw.y; y <= yBound; y++) {
                    Point ne = new Point(x, y);

                    if (isSquarePresent(map, nw, ne)) {
                        squareCount++;
                    }
                }
            }

        }

        return squareCount;

    }

}