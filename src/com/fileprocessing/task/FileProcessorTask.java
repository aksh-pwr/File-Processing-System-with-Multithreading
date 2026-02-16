package com.fileprocessing.task;

import java.nio.file.*;
import java.util.*;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public class FileProcessorTask implements Callable<Map<String, Object>> {

    private final Path filePath;
    private final AtomicInteger counter;

    public FileProcessorTask(Path filePath, AtomicInteger counter) {
        this.filePath = filePath;
        this.counter = counter;
    }

    @Override
    public Map<String, Object> call() throws Exception {
        Map<String, Object> result = new HashMap<>();
        long start = System.currentTimeMillis();

        String fileName = filePath.getFileName().toString();
        List<String> lines = Files.readAllLines(filePath);

        long words = lines.stream()
                .flatMap(l -> Arrays.stream(l.split("\\s+")))
                .filter(w -> !w.isEmpty())
                .count();

        long size = Files.size(filePath);

        Thread.sleep(100); // simulate processing time

        long time = System.currentTimeMillis() - start;
        int num = counter.incrementAndGet();

        result.put("file", fileName);
        result.put("thread", Thread.currentThread().getName());
        result.put("lines", lines.size());
        result.put("words", words);
        result.put("size_bytes", size);
        result.put("time_ms", time);
        result.put("processed_no", num);

        return result;
    }
}
