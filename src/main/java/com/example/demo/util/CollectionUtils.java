package com.example.demo.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Collection helpers riddled with JDK 7-era idioms:
 * - Explicit generic type args on constructors
 * - Manual frequency counting -> Collectors.groupingBy + counting
 * - Collections.unmodifiableMap wrap on literal -> Map.of
 * - Manual distinct loop -> stream().distinct()
 */
public final class CollectionUtils {

    private CollectionUtils() {}

    public static <T> List<T> distinct(List<T> input) {
        List<T> result = new ArrayList<T>();
        Set<T> seen = new HashSet<T>();
        for (int i = 0; i < input.size(); i++) {
            T item = input.get(i);
            if (!seen.contains(item)) {
                seen.add(item);
                result.add(item);
            }
        }
        return result;
    }

    public static <T> Map<T, Integer> frequency(List<T> input) {
        Map<T, Integer> counts = new HashMap<T, Integer>();
        for (T item : input) {
            Integer current = counts.get(item);
            if (current == null) {
                counts.put(item, 1);
            } else {
                counts.put(item, current + 1);
            }
        }
        return counts;
    }

    public static Map<String, String> defaultHeaders() {
        // Explicit diamond + unmodifiableMap around literal — Map.of candidate
        Map<String, String> m = new HashMap<String, String>();
        m.put("Content-Type", "application/json");
        m.put("Accept", "application/json");
        m.put("X-Client", "jdk-updater-demo");
        return Collections.unmodifiableMap(m);
    }

    public static <T extends Comparable<T>> T minOrNull(List<T> input) {
        // null-return pattern — Optional<T> candidate
        if (input == null || input.isEmpty()) return null;
        T best = input.get(0);
        for (int i = 1; i < input.size(); i++) {
            if (input.get(i).compareTo(best) < 0) {
                best = input.get(i);
            }
        }
        return best;
    }
}
