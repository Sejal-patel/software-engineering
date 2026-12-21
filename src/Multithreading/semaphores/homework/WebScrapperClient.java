package Multithreading.semaphores.homework;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class WebScrapperClient {
    public static void main(String[] args) {
        String[] urls = new String[100];

        for (int i = 0; i < urls.length; i++) {
            urls[i] = "http://example.com/page" + i;
        }

        ExecutorService executorService = Executors.newFixedThreadPool(10);
        String fixedResult = executeTasks(executorService, urls);
        System.out.println("Total execution time (fixed thread pool): " + fixedResult);

        ExecutorService executorService2 = Executors.newCachedThreadPool();
        String cachedResult = executeTasks(executorService2, urls);
        System.out.println("Total execution time (cached thread pool): " + cachedResult);
    }

    private static String executeTasks(ExecutorService executorService, String[] urls) {
        long startTime = System.currentTimeMillis();
        List<Future<Void>> futures = new ArrayList<>();
        for (String url : urls) {
            futures.add(executorService.submit(new WebScrapper(url)));
        }
        for (Future<Void> future : futures) {
            try {
                future.get();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        executorService.shutdown();
        long endTime = System.currentTimeMillis();
        String result = "Total execution time: " + (endTime - startTime) + " ms";
        return result;
    }
}
