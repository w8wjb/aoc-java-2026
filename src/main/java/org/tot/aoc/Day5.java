package org.tot.aoc;

import java.util.*;
import java.util.regex.Pattern;

public class Day5 {


    private enum Op {
        APPEND,
        MULTIPLY,
        DIVIDE,
        REPLACE,
        OCTAL,
        BKSP
    }

    private record Button(Op op, int a, int b, String def) {

        static Button parse(String def) {


            if ("oct".equals(def)) {
                return new Button(Op.OCTAL, 0, 0, def);
            } else if ("bksp".equals(def)) {
                return new Button(Op.BKSP, 0, 0, def);
            } else if (def.startsWith("*")) {
                return new Button(Op.MULTIPLY, Integer.parseInt(def.substring(1)), 0, def);
            } else if (def.startsWith("/")) {
                return new Button(Op.DIVIDE, Integer.parseInt(def.substring(1)), 0, def);
            } else if (def.contains("->")) {
                String[] params = def.split("->");
                return new Button(Op.REPLACE, Integer.parseInt(params[0]), Integer.parseInt(params[1]), def);
            } else {
                return new Button(Op.APPEND, Integer.parseInt(def), 0, def);
            }

        }

        long apply(long display) {

            switch (op) {
                case APPEND -> {
                    return display * 10 + a;
                }
                case MULTIPLY -> {
                    return display * a;
                }
                case DIVIDE -> {
                    return display / a;
                }
                case REPLACE -> {
                    String tmp = String.valueOf(display);
                    tmp = tmp.replace(String.valueOf(a), String.valueOf(b));
                    return Long.parseLong(tmp);
                }
                case OCTAL -> {
                    return Long.parseLong(Long.toOctalString(display));
                }
                case BKSP -> {
                    return display / 10;
                }
                default -> {
                    throw new IllegalStateException("Unhandled operation");
                }
            }
        }

        @Override
        public String toString() {
            return def;
        }
    }


    List<Button> parseInput(String input) {

        Pattern regex = Pattern.compile("\\[([^]]+)]");

        List<Button> buttons = new ArrayList<>();

        var matcher = regex.matcher(input);
        while (matcher.find()) {
            String def = matcher.group(1);
            buttons.add(Button.parse(def));
        }

        return buttons;
    }


    public long solvePuzzle1(String input) {


        List<Button> buttons = parseInput(input);

        Set<Long> cookTimes = new HashSet<>();
        cookTimes.add(0L);

        Deque<List<Button>> queue = new LinkedList<>();

        // prime the queue
        for (var b : buttons) {
            queue.add(List.of(b));
        }

        while (!queue.isEmpty()) {
            List<Button> seq = queue.poll();

            long display = 0;
            for (var button : seq) {
                display = button.apply(display);
            }
            cookTimes.add(display);

            if (seq.size() < 3) {
                for (var nextButton : buttons) {
                    List<Button> nextSeq = new ArrayList<>(seq);
                    nextSeq.add(nextButton);
                    queue.add(nextSeq);
                }
            }

        }

        return cookTimes.stream().reduce(0L, Long::sum);
    }

    public long solvePuzzle2(String input) {

        List<Button> buttons = parseInput(input);

        Set<Long> cookTimes = new HashSet<>();
        cookTimes.add(0L);


        Deque<Long> queue = new LinkedList<>();

        // prime the queue
        queue.add(0L);

        while (!queue.isEmpty()) {
            long display = queue.poll();

            for (var button : buttons) {
                long newDisplay = button.apply(display);

                if (newDisplay > 9999) {
                    continue;
                }
                if (cookTimes.add(newDisplay)) {
                    queue.add(newDisplay);
                }
            }


        }

        return cookTimes.stream().reduce(0L, Long::sum);

    }

}