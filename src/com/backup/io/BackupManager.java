
package com.backup.io;

import com.backup.data.BackupData;
import com.backup.version.VersionManager;
import com.backup.utils.FileUtils;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.zip.*;

public class BackupManager {

    private static final String BACKUP_DIR = "backups/";
    private VersionManager versionManager = new VersionManager();

    public BackupManager() {
        new File(BACKUP_DIR).mkdirs();
    }

    public static Object convertValue(String value, String type) {
        try {
            switch (type) {
                case "Integer": return Integer.parseInt(value);
                case "Double": return Double.parseDouble(value);
                case "Boolean": return Boolean.parseBoolean(value);
                default: return value;
            }
        } catch (Exception e) {
            return value;
        }
    }

    public void createBackup(String desc, Map<String, Object> data) throws Exception {
        BackupData b = new BackupData(desc, data);
        String ts = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String base = BACKUP_DIR + "backup_" + ts;

        // Binary
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(base + ".dat"))) {
            oos.writeObject(b);
        }

        // Compressed
        try (ObjectOutputStream oos = new ObjectOutputStream(new GZIPOutputStream(new FileOutputStream(base + ".dat.gz")))) {
            oos.writeObject(b);
        }

        // CSV + JSON
        CSVHandler.exportCSV(data, base + ".csv");
        JSONHandler.exportJSON(data, base + ".json");

        // Version
        versionManager.saveVersion(b);

        System.out.println("Backup created successfully!");
    }

    public BackupData restoreFromBinary(String path) throws Exception {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            return (BackupData) ois.readObject();
        }
    }

    public BackupData restoreFromCompressed(String path) throws Exception {
        try (ObjectInputStream ois = new ObjectInputStream(new GZIPInputStream(new FileInputStream(path)))) {
            return (BackupData) ois.readObject();
        }
    }

    public Map<String, Object> importFromCSV(String path) throws Exception {
        return CSVHandler.importCSV(path);
    }

    public List<BackupData> listAllVersions() throws Exception {
        return versionManager.listVersions();
    }

    public void cleanupOldBackups(int days) {
        File dir = new File(BACKUP_DIR);
        long cutoff = System.currentTimeMillis() - (days * 86400000L);
        for (File f : dir.listFiles()) {
            if (f.lastModified() < cutoff) f.delete();
        }
        System.out.println("Cleanup done.");
    }

    public void printStatistics() {
        File dir = new File(BACKUP_DIR);
        long size = FileUtils.getDirectorySize(dir);
        System.out.println("Total backup size: " + (size / 1024) + " KB");
        System.out.println("Total files: " + dir.list().length);
    }

    public void compareBackups(String f1, String f2) throws Exception {
        BackupData b1 = restoreFromBinary(f1);
        BackupData b2 = restoreFromBinary(f2);

        System.out.println("Differences:");
        for (String k : b1.getData().keySet()) {
            if (!Objects.equals(b1.getData().get(k), b2.getData().get(k))) {
                System.out.println(k + " changed");
            }
        }
    }

    public void mergeBackups(String f1, String f2) throws Exception {
        BackupData b1 = restoreFromBinary(f1);
        BackupData b2 = restoreFromBinary(f2);

        Map<String, Object> merged = b1.getData();
        merged.putAll(b2.getData());

        createBackup("Merged Backup", merged);
    }

    public void scheduleAutoBackup(int seconds) {
        Timer t = new Timer();
        t.schedule(new TimerTask() {
            public void run() {
                try {
                    Map<String, Object> sample = new HashMap<>();
                    sample.put("auto", "true");
                    createBackup("Auto Backup", sample);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, 0, seconds * 1000L);

        System.out.println("Auto backup scheduled every " + seconds + " seconds.");
    }
}
