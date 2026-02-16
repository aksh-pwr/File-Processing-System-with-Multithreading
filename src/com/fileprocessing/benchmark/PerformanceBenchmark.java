package com.fileprocessing.benchmark;

import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

import com.fileprocessing.task.FileProcessorTask;

public class PerformanceBenchmark {

    private static List<Path> files = new ArrayList<>();

    // Load files once
    public static void loadFiles(String dir) throws Exception {
        files.clear();
        Files.walk(Paths.get(dir))
                .filter(Files::isRegularFile)
                .forEach(files::add);
    }

    // Run benchmark with N threads
    public static long runTest(int threads) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        AtomicInteger counter = new AtomicInteger(0);

        long start = System.currentTimeMillis();
        List<Future<?>> futures = new ArrayList<>();

        for (Path f : files) {
            futures.add(pool.submit(new FileProcessorTask(f, counter)));
        }

        for (Future<?> f : futures) {
            f.get();
        }

        pool.shutdown();
        long end = System.currentTimeMillis();

        return end - start;
    }

    // Main benchmark runner
    public static void runBenchmark(String dir) throws Exception {
        loadFiles(dir);

        if (files.isEmpty()) {
            System.out.println("No files found for benchmark!");
            return;
        }

        int[] threadCounts = {1, 2, 4, 8};
        Map<Integer, Long> results = new LinkedHashMap<>();

        System.out.println("\n=== PERFORMANCE BENCHMARK ===");
        System.out.println("Files: " + files.size());
        System.out.println("--------------------------------");

        for (int t : threadCounts) {
            long time = runTest(t);
            results.put(t, time);
            System.out.println("Threads: " + t + " | Time: " + time + " ms");
        }

        System.out.println("\n=== SPEEDUP REPORT ===");
        long single = results.get(1);

        for (int t : threadCounts) {
            double speedup = (double) single / results.get(t);
            System.out.printf("Threads %d -> Speedup: %.2fx%n", t, speedup);
        }
    }
}
