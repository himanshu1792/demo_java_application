package com.example.demo.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * File reading helpers using the pre-NIO2 API.
 * Migration candidates:
 * - Manual try/finally close -> try-with-resources
 * - FileReader + BufferedReader loop -> java.nio.file.Files.readAllLines / Files.lines
 * - Multi-catch split across clauses
 */
public final class FileUtils {

    private FileUtils() {}

    public static List<String> readAllLines(String path) throws IOException {
        List<String> lines = new ArrayList<String>();
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(path));
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException ignored) {
                    // swallowed
                }
            }
        }
        return lines;
    }

    public static String readFirstLine(String path) {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(path));
            return reader.readLine();
        } catch (java.io.FileNotFoundException e) {
            return null;
        } catch (IOException e) {
            return null;
        } finally {
            if (reader != null) {
                try { reader.close(); } catch (IOException ignored) {}
            }
        }
    }
}
