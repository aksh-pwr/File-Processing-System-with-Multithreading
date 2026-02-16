package com.fileprocessing.monitor;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;

public class ThreadMonitor {

    public static void printThreadStats() {

        ThreadMXBean threadBean = ManagementFactory.getThreadMXBean();

        System.out.println("\n=== THREAD MONITORING DASHBOARD ===");

        // Total threads
        System.out.println("Total Threads: " + threadBean.getThreadCount());
        System.out.println("Peak Threads: " + threadBean.getPeakThreadCount());
        System.out.println("Daemon Threads: " + threadBean.getDaemonThreadCount());

        // CPU Time support
        if (threadBean.isThreadCpuTimeSupported()) {
            threadBean.setThreadCpuTimeEnabled(true);
            long[] threadIds = threadBean.getAllThreadIds();

            System.out.println("\nThread CPU Time:");
            for (long id : threadIds) {
                long cpuTime = threadBean.getThreadCpuTime(id);
                if (cpuTime != -1) {
                    System.out.println("Thread ID " + id + " CPU Time: " + cpuTime / 1_000_000 + " ms");
                }
            }
        }

        System.out.println("=================================\n");
    }
}
