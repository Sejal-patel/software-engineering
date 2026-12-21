package Multithreading.semaphores.homework;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FindnNumOfCores {
    public static void main(String[] args) {

        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Number of available cores: " + cores);

        List<Integer> coresArray = new ArrayList<>();

        for (int i = 1; i <= 100000000; i++) {
            coresArray.add(i);
        }
        System.out.println("Array initialized with " + coresArray.size() + " elements.");
        // int cores = 10;
        int offset = coresArray.size() / cores;

        ExecutorService executor = Executors.newFixedThreadPool(cores);
        List<Future<Long>> futures = new ArrayList<>();
        for (int i = 0; i < cores; i++) {
            int start = i * offset;
            int end = (i == cores - 1) ? coresArray.size() : (i + 1) * offset;
            System.out.println("Core " + i + " will process elements from " + start + " to " + (end - 1));

            ArraySum task = new ArraySum(coresArray, start, end);
            Future<Long> futureSum = executor.submit(task);
            futures.add(futureSum);
        }
        
        long totalSum = 0L;
        for (Future<Long> future : futures) {
            try {
                totalSum += future.get();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        executor.shutdown();
        System.out.println("Total sum: " + totalSum);
    }
}
