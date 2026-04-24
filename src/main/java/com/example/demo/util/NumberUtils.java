package com.example.demo.util;

import java.util.ArrayList;
import java.util.List;

/**
 * Number helpers full of for-loops that map 1:1 onto Stream operations.
 */
public final class NumberUtils {

    private NumberUtils() {}

    public static int sum(List<Integer> values) {
        // -> values.stream().mapToInt(Integer::intValue).sum()
        int total = 0;
        for (int i = 0; i < values.size(); i++) {
            total += values.get(i);
        }
        return total;
    }

    public static double average(List<Integer> values) {
        // -> values.stream().mapToInt(Integer::intValue).average().orElse(0.0)
        if (values.isEmpty()) return 0.0;
        int total = 0;
        for (Integer v : values) {
            total += v;
        }
        return (double) total / values.size();
    }

    public static List<Integer> doubled(List<Integer> values) {
        // -> .stream().map(v -> v * 2).collect(toList())
        List<Integer> result = new ArrayList<Integer>();
        for (Integer v : values) {
            result.add(v * 2);
        }
        return result;
    }

    public static List<Integer> evens(List<Integer> values) {
        // -> .stream().filter(v -> v % 2 == 0).collect(toList())
        List<Integer> result = new ArrayList<Integer>();
        for (Integer v : values) {
            if (v % 2 == 0) {
                result.add(v);
            }
        }
        return result;
    }

    public static int max(List<Integer> values) {
        // -> .stream().max(Integer::compareTo).orElseThrow()
        if (values.isEmpty()) {
            throw new IllegalArgumentException("empty");
        }
        int best = values.get(0);
        for (int i = 1; i < values.size(); i++) {
            if (values.get(i) > best) {
                best = values.get(i);
            }
        }
        return best;
    }
}
