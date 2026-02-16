package com.fileprocessing.main;

import java.util.Scanner;

import com.fileprocessing.benchmark.PerformanceBenchmark;
import com.fileprocessing.manager.FileProcessingManager;
import com.fileprocessing.monitor.ThreadMonitor;

public class MainApp {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== MULTITHREADED FILE PROCESSING SYSTEM ===");
            System.out.println("1. Process Directory (Thread Pool)");
            System.out.println("2. Producer-Consumer Example");
            System.out.println("3. Thread Monitoring");
            System.out.println("4. Performance Benchmark");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter directory path: ");
                    String dir = sc.nextLine();

                    System.out.print("Enter thread pool size (4 recommended): ");
                    int threads = sc.nextInt();

                    FileProcessingManager manager = new FileProcessingManager(threads);
                    manager.processDirectory(dir);
                    break;

                case 2:
                    System.out.println("\nStarting Producer-Consumer example...\n");
                    ProducerConsumerExample pc = new ProducerConsumerExample();
                    pc.startDemo();
                    break;

                case 3:
                    ThreadMonitor.printThreadStats();
                    break;

                case 4:
                    System.out.print("Enter directory path for benchmark: ");
                    String benchDir = sc.nextLine();
                    PerformanceBenchmark.runBenchmark(benchDir);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
