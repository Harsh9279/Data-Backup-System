
package com.backup.data;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.*;

public class BackupData implements Serializable {
    private static final long serialVersionUID = 1L;

    private String backupId;
    private Date backupTime;
    private Map<String, Object> data;
    private String description;

    public BackupData(String description, Map<String, Object> data) {
        this.backupId = UUID.randomUUID().toString();
        this.backupTime = new Date();
        this.description = description;
        this.data = new HashMap<>(data);
    }

    public String getBackupId() { return backupId; }
    public Date getBackupTime() { return backupTime; }
    public String getDescription() { return description; }
    public Map<String, Object> getData() { return new HashMap<>(data); }

    public String detailedString() {
        StringBuilder sb = new StringBuilder();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sb.append("Backup ID: ").append(backupId).append("\n");
        sb.append("Time: ").append(sdf.format(backupTime)).append("\n");
        sb.append("Description: ").append(description).append("\n");
        sb.append("Data Items: ").append(data.size()).append("\n");
        sb.append("Data:\n");
        int i = 1;
        for (Map.Entry<String, Object> e : data.entrySet()) {
            sb.append(i++).append(". ").append(e.getKey())
              .append(" = ").append(e.getValue())
              .append(" (").append(e.getValue().getClass().getSimpleName()).append(")\n");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return backupId + " | " + description + " | " + backupTime;
    }
}
