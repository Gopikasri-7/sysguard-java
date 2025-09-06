package org.example;

import java.util.Scanner;

public class Main {
    private static volatile boolean running = false;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SystemStats stats = new SystemStats();

        while (true) {
            System.out.println("\n--- SysGuard ---");
            System.out.println("1. View System Stats (Real-Time)");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine().trim();

            if ("1".equals(choice)) {
                running = true;
                Thread display = new Thread(() -> {
                    while (running) {
                        double cpu = stats.getCpuLoad();
                        long total = stats.getTotalMemoryMB();
                        long used = stats.getUsedMemoryMB();
                        long free = stats.getFreeMemoryMB();
                        SystemStats.DiskInfo d = stats.getDiskInfo();

                        String cpuBar = stats.makeProgressBar(cpu);
                        double memPercent = (used * 100.0) / total;
                        String memBar = stats.makeProgressBar(memPercent);

                        Logger.log("CPU " + cpuBar);
                        Logger.log("MEM " + memBar + " (" + used + "MB / " + total + "MB)");
                        Logger.log("DISK " + d.mount + ": " + d.usedMB + "MB / " + d.totalMB + "MB");

                        Logger.log("Top 5 Processes:");
                        for (String s : stats.getTopProcesses()) {
                            Logger.log("  " + s);
                        }

                        Logger.log("-----------------------------------");

                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }, "SysGuard-Display");

                display.setDaemon(true);
                display.start();

                System.out.println("Monitoring... press ENTER to stop.");
                sc.nextLine();
                running = false;
                try { display.join(2500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                Logger.log("Stopped monitoring.");
            } else if ("2".equals(choice)) {
                Logger.log("Exiting SysGuard.");
                break;
            } else {
                System.out.println("Invalid choice. Enter 1 or 2.");
            }
        }

        sc.close();
    }
}
