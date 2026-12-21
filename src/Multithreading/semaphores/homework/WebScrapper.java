package Multithreading.semaphores.homework;

import java.util.concurrent.Callable;

public class WebScrapper implements Callable<Void> {

    private String url;

    public WebScrapper(String url) {
        this.url = url;
    }
    
    @Override
    public Void call() {
        try {
            Thread.sleep(200); // Simulate scraping delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }
}
