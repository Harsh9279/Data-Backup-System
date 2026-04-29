
package com.backup.io;

import java.io.*;
import java.util.*;

public class JSONHandler {

    // Minimal JSON (no external libs)
    public static void exportJSON(Map<String, Object> data, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            w.write("{\n");
            int i = 0;
            for (Map.Entry<String, Object> e : data.entrySet()) {
                w.write("  \"" + e.getKey() + "\": \"" + e.getValue() + "\"");
                if (++i < data.size()) w.write(",");
                w.write("\n");
            }
            w.write("}");
        }
    }

    public static Map<String, Object> importJSON(String path) throws IOException {
        Map<String, Object> map = new HashMap<>();
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("\"")) {
                    String[] parts = line.replace("\"", "").replace(",", "").split(":");
                    if (parts.length == 2) {
                        map.put(parts[0].trim(), parts[1].trim());
                    }
                }
            }
        }
        return map;
    }
}
