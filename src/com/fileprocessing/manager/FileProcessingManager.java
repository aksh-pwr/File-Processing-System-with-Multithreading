package com.fileprocessing.manager;

import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

import com.fileprocessing.task.FileProcessorTask;

public class FileProcessingManager {

    private ExecutorService threadPool;
    private AtomicInteger processedFiles = new AtomicInteger(0);

    public FileProcessingManager(int poolSize) {
        threadPool = Executors.newFixedThreadPool(poolSize);
    }

    public void processDirectory(String dirPath) throws Exception {

        List<Path> files = new ArrayList<>();

        // Collect files
        Files.walk(Paths.get(dirPath))
                .filter(Files::isRegularFile)
                .forEach(files::add);

        if (files.isEmpty()) {
            System.out.println("No files found in directory!");
            return;
        }

        System.out.println("Found " + files.size() + " files");
        System.out.println("Processing with " + ((ThreadPoolExecutor) threadPool).getCorePoolSize() + " threads...\n");

        List<Future<Map<String, Object>>> futures = new ArrayList<>();

        // Submit tasks
        for (Path file : files) {
            FileProcessorTask task = new FileProcessorTask(file, processedFiles);
            futures.add(threadPool.submit(task));
        }

        // Print results
        for (Future<Map<String, Object>> future : futures) {
            Map<String, Object> result = future.get();
            System.out.println(result);
        }

        shutdown();
    }

    private void shutdown() {
        threadPool.shutdown();
        try {
            if (!threadPool.awaitTermination(10, TimeUnit.SECONDS)) {
                threadPool.shutdownNow();
            }
        } catch (InterruptedException e) {
            threadPool.shutdownNow();
            Thread.currentThread().interrupt();
        }
        System.out.println("\nThread pool shutdown completed.");
    }
}
