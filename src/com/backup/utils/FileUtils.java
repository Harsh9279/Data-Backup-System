
package com.backup.utils;

import java.io.File;

public class FileUtils {

    public static long getDirectorySize(File dir) {
        long size = 0;
        File[] files = dir.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isFile()) size += f.length();
                else size += getDirectorySize(f);
            }
        }
        return size;
    }
}
