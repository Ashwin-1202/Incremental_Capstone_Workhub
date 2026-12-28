package dao;

import java.util.*;
import java.util.concurrent.*;

public class ConcurrencyDemo {

    /** Simulates an I/O-bound load of one table (replace with service call in Sprint 4). */
    private static String loadTable(String tableName) {
        try { Thread.sleep(1000); } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return tableName + " loaded (" + Thread.currentThread().getName() + ")";
    }

    public static void main(String[] args) throws Exception {
        List<String> tables = List.of(
                "Employee", "Department", "Plant",
                "LeaveRequest", "Timesheet", "PerformanceReview");

        // ---- Sequential ----
        long seqStart = System.currentTimeMillis();
        System.out.println("Sequential BEFORE: " + new Date(seqStart));
        for (String t : tables) loadTable(t);
        long seqEnd = System.currentTimeMillis();
        System.out.println("Sequential AFTER : " + new Date(seqEnd));
        System.out.println("Sequential time  : " + (seqEnd - seqStart) + " ms\n");

        // ---- Concurrent (worker pool of 6) ----
        ExecutorService pool = Executors.newFixedThreadPool(6);
        long conStart = System.currentTimeMillis();
        System.out.println("Concurrent BEFORE: " + new Date(conStart));

        List<Callable<String>> tasks = new ArrayList<>();
        for (String t : tables) tasks.add(() -> loadTable(t));

        List<Future<String>> futures = pool.invokeAll(tasks);   // blocks until all done
        for (Future<String> f : futures) System.out.println("  -> " + f.get());

        long conEnd = System.currentTimeMillis();
        pool.shutdown();
        System.out.println("Concurrent AFTER : " + new Date(conEnd));
        System.out.println("Concurrent time  : " + (conEnd - conStart) + " ms");
    }
}