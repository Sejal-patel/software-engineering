package Multithreading;
import java.util.concurrent.Callable;

public class NumberMultiplier implements Callable<Integer> {

    private int x;

    public NumberMultiplier(int x) {
        this.x = x;
    }

    @Override
    public Integer call() throws Exception {
        Thread.sleep(10000); // sleep for 10 seconds
        return x * x;
    }
    
}
