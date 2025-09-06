package org.example;

import java.io.File;
import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;
import java.util.*;

public class SystemStats {
    private final OperatingSystemMXBean osBean;

    public SystemStats() {
        osBean = ManagementFactory.getPlatformMXBean(OperatingSystemMXBean.class);
    }

    public double getCpuLoad() {
        double v = osBean.getSystemCpuLoad();
        if (v < 0) return 0.0;
        return v * 100.0;
    }

    public long getTotalMemoryMB() {
        return osBean.getTotalPhysicalMemorySize() / (1024L * 1024L);
    }

    public long getFreeMemoryMB() {
        return osBean.getFreePhysicalMemorySize() / (1024L * 1024L);
    }

    public long getUsedMemoryMB() {
        return getTotalMemoryMB() - getFreeMemoryMB();
    }

    public DiskInfo getDiskInfo() {
        File[] roots = File.listRoots();
        File root = roots.length > 0 ? roots[0] : new File("/");
        long total = root.getTotalSpace() / (1024L * 1024L);
        long free = root.getFreeSpace() / (1024L * 1024L);
        long used = total - free;
        return new DiskInfo(root.getAbsolutePath(), total, used, free);
    }

    public static class DiskInfo {
        public final String mount;
        public final long totalMB;
        public final long usedMB;
        public final long freeMB;
        public DiskInfo(String mount, long totalMB, long usedMB, long freeMB) {
            this.mount = mount;
            this.totalMB = totalMB;
            this.usedMB = usedMB;
            this.freeMB = freeMB;
        }
    }

    public String makeProgressBar(double percent) {
        int totalBars = 20;
        int filled = (int) (percent / 100 * totalBars);
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < totalBars; i++) {
            sb.append(i < filled ? "#" : "-");
        }
        sb.append("] ").append(String.format("%.1f%%", percent));
        return sb.toString();
    }

    public List<String> getTopProcesses() {
        List<String> list = new ArrayList<>();
        ProcessHandle.allProcesses()
                .filter(ProcessHandle::isAlive)
                .limit(5)
                .forEach(ph -> {
                    String info = ph.info().command().orElse("Unknown");
                    long pid = ph.pid();
                    list.add("PID " + pid + " - " + info);
                });
        return list;
    }
}
