
package com.backup.version;

import com.backup.data.BackupData;

import java.io.*;
import java.util.*;

public class VersionManager {

    private static final String VERSION_DIR = "versions/";

    public VersionManager() {
        new File(VERSION_DIR).mkdirs();
    }

    public void saveVersion(BackupData backup) throws IOException {
        String path = VERSION_DIR + "version_" + backup.getBackupId() + ".dat";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(backup);
        }
    }

    public List<BackupData> listVersions() throws IOException, ClassNotFoundException {
        List<BackupData> list = new ArrayList<>();
        File dir = new File(VERSION_DIR);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".dat"));
        if (files != null) {
            for (File f : files) {
                try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
                    list.add((BackupData) ois.readObject());
                }
            }
        }
        list.sort((a, b) -> b.getBackupTime().compareTo(a.getBackupTime()));
        return list;
    }
}
