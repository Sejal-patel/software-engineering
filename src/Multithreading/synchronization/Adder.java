package Multithreading.synchronization;

import java.util.concurrent.Callable;
import java.util.concurrent.locks.Lock;

public class Adder implements Callable<Void> {

    private Value valueToAdd;
    private Lock lock;


    public Adder(Value valueToAdd, Lock lock) {
        this.valueToAdd = valueToAdd;
        this.lock = lock;
    }

    public Void call() throws Exception {
        // lock.lock(); // try to acquire the lock before modifying the shared value
        for (int i = 0; i < 100; i++) {
            synchronized (valueToAdd) {
                this.valueToAdd.x += i;
                System.out.println("Adder is adding: " + valueToAdd.getX());
            }
        }
        // lock.unlock();
        return null;
    }
}
