
package com.backup.io;

import java.io.*;
import java.util.*;

public class CSVHandler {

    public static void exportCSV(Map<String, Object> data, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            w.write("Key,Value,Type\n");
            for (Map.Entry<String, Object> e : data.entrySet()) {
                w.write(e.getKey() + "," + e.getValue() + "," + e.getValue().getClass().getSimpleName() + "\n");
            }
        }
    }

    public static Map<String, Object> importCSV(String path) throws IOException {
        Map<String, Object> map = new HashMap<>();
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line;
            boolean first = true;
            while ((line = r.readLine()) != null) {
                if (first) { first = false; continue; }
                String[] p = line.split(",");
                if (p.length >= 3) {
                    map.put(p[0], BackupManager.convertValue(p[1], p[2]));
                }
            }
        }
        return map;
    }
}
