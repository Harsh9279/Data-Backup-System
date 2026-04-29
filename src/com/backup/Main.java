
package com.backup;

import com.backup.io.BackupManager;
import com.backup.data.BackupData;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BackupManager manager = new BackupManager();

        while (true) {
            System.out.println("\n=== DATA BACKUP SYSTEM ===");
            System.out.println("1. Create New Backup");
            System.out.println("2. Restore from Binary");
            System.out.println("3. Restore from Compressed");
            System.out.println("4. Import from CSV");
            System.out.println("5. List All Versions");
            System.out.println("6. Cleanup Old Backups");
            System.out.println("7. Backup Statistics");
            System.out.println("8. Compare Two Backups");
            System.out.println("9. Merge Two Backups");
            System.out.println("10. Schedule Automatic Backups");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");

            int ch = Integer.parseInt(sc.nextLine());

            try {
                switch (ch) {
                    case 1: {
                        Map<String, Object> data = new HashMap<>();
                        System.out.print("Enter backup description: ");
                        String desc = sc.nextLine();

                        while (true) {
                            System.out.print("Enter key: ");
                            String key = sc.nextLine();
                            System.out.print("Enter value: ");
                            String value = sc.nextLine();
                            System.out.print("Enter type (String/Integer/Double/Boolean): ");
                            String type = sc.nextLine();

                            Object val = BackupManager.convertValue(value, type);
                            data.put(key, val);

                            System.out.print("Add more items? (y/n): ");
                            if (!sc.nextLine().equalsIgnoreCase("y")) break;
                        }

                        manager.createBackup(desc, data);
                        break;
                    }
                    case 2: {
                        System.out.print("Enter binary file path: ");
                        String path = sc.nextLine();
                        BackupData b = manager.restoreFromBinary(path);
                        System.out.println(b.detailedString());
                        break;
                    }
                    case 3: {
                        System.out.print("Enter compressed file path: ");
                        String path = sc.nextLine();
                        BackupData b = manager.restoreFromCompressed(path);
                        System.out.println(b.detailedString());
                        break;
                    }
                    case 4: {
                        System.out.print("Enter CSV file path: ");
                        String path = sc.nextLine();
                        Map<String, Object> map = manager.importFromCSV(path);
                        System.out.println("Imported Data: " + map);
                        break;
                    }
                    case 5: {
                        manager.listAllVersions().forEach(System.out::println);
                        break;
                    }
                    case 6: {
                        System.out.print("Enter days to keep backups: ");
                        int days = Integer.parseInt(sc.nextLine());
                        manager.cleanupOldBackups(days);
                        break;
                    }
                    case 7: {
                        manager.printStatistics();
                        break;
                    }
                    case 8: {
                        System.out.print("Enter first file: ");
                        String f1 = sc.nextLine();
                        System.out.print("Enter second file: ");
                        String f2 = sc.nextLine();
                        manager.compareBackups(f1, f2);
                        break;
                    }
                    case 9: {
                        System.out.print("Enter first file: ");
                        String f1 = sc.nextLine();
                        System.out.print("Enter second file: ");
                        String f2 = sc.nextLine();
                        manager.mergeBackups(f1, f2);
                        break;
                    }
                    case 10: {
                        System.out.print("Enter interval in seconds: ");
                        int sec = Integer.parseInt(sc.nextLine());
                        manager.scheduleAutoBackup(sec);
                        break;
                    }
                    case 11:
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
