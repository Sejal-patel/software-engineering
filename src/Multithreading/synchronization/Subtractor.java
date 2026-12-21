package Multithreading.synchronization;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.Lock;

public class Subtractor implements Callable<Void> {

    private Value valueToSubtract;
    private Lock lock;

    public Subtractor(Value valueToSubtract, Lock lock) {
        this.valueToSubtract = valueToSubtract;
        this.lock = lock;
    }

    public Void call() throws Exception {
        // lock.lock();
        for (int i = 0; i < 100; i++) {
            synchronized (valueToSubtract) {
                valueToSubtract.x -= i;
                System.out.println("Subtractor is subtracting: " + valueToSubtract.getX());
            }
        }
        // lock.unlock();
        return null;
    }
}
