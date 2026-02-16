package com.fileprocessing.queue;

import java.nio.file.Path;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ConcurrentFileQueue {

    private final BlockingQueue<Path> queue;

    public ConcurrentFileQueue(int capacity) {
        this.queue = new LinkedBlockingQueue<>(capacity);
    }

    // Producer adds file
    public void addFile(Path file) throws InterruptedException {
        queue.put(file);
        System.out.println("File added to queue: " + file.getFileName());
    }

    // Consumer takes file
    public Path takeFile() throws InterruptedException {
        return queue.take();
    }

    public int size() {
        return queue.size();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}
