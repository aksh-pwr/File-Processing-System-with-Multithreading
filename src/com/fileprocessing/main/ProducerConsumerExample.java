package com.fileprocessing.main;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

import com.fileprocessing.queue.ConcurrentFileQueue;

public class ProducerConsumerExample {

    private final ConcurrentFileQueue queue = new ConcurrentFileQueue(5);

    // Producer Thread
    class Producer implements Runnable {
        private final List<String> files;

        public Producer(List<String> files) {
            this.files = files;
        }

        @Override
        public void run() {
            try {
                for (String f : files) {
                    Path path = Paths.get(f);
                    queue.addFile(path);
                    Thread.sleep(100); // simulate delay
                }

                // Signal consumers to stop
                queue.addFile(Paths.get("END"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Consumer Thread
    class Consumer implements Runnable {
        private final String name;

        public Consumer(String name) {
            this.name = name;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    Path file = queue.takeFile();

                    if (file.toString().equals("END")) {
                        // Put END back for other consumers
                        queue.addFile(file);
                        break;
                    }

                    System.out.println(name + " processing: " + file.getFileName());
                    Thread.sleep(200); // simulate processing
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            System.out.println(name + " finished.");
        }
    }

    // Run Demo
    public void startDemo() throws Exception {

        List<String> files = Arrays.asList(
                "file1.txt", "file2.txt", "file3.txt",
                "file4.txt", "file5.txt", "file6.txt"
        );

        Thread producer = new Thread(new Producer(files), "Producer");

        Thread c1 = new Thread(new Consumer("Consumer-1"));
        Thread c2 = new Thread(new Consumer("Consumer-2"));
        Thread c3 = new Thread(new Consumer("Consumer-3"));

        producer.start();
        c1.start();
        c2.start();
        c3.start();

        producer.join();
        c1.join();
        c2.join();
        c3.join();

        System.out.println("\nProducer-Consumer demo completed.");
    }
}
