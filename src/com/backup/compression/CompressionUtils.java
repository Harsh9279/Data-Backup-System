
package com.backup.compression;

import java.io.*;
import java.util.zip.*;

public class CompressionUtils {

    public static void compressFile(String input, String output) throws IOException {
        try (GZIPOutputStream gos = new GZIPOutputStream(new FileOutputStream(output));
             FileInputStream fis = new FileInputStream(input)) {

            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) > 0) {
                gos.write(buffer, 0, len);
            }
        }
    }

    public static void decompressFile(String input, String output) throws IOException {
        try (GZIPInputStream gis = new GZIPInputStream(new FileInputStream(input));
             FileOutputStream fos = new FileOutputStream(output)) {

            byte[] buffer = new byte[1024];
            int len;
            while ((len = gis.read(buffer)) > 0) {
                fos.write(buffer, 0, len);
            }
        }
    }
}
