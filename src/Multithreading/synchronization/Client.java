package Multithreading.synchronization;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Client {
    public static void main(String[] args) throws InterruptedException, ExecutionException {

        Lock lock = new ReentrantLock();

        Value sharedValue = new Value(0);

        Adder adder = new Adder(sharedValue, lock);
        Subtractor subtractor = new Subtractor(sharedValue, lock);

        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Future<Void> adderFuture = executorService.submit(adder);
        Future<Void> subtractorFuture = executorService.submit(subtractor);

        adderFuture.get();
        subtractorFuture.get();

        System.out.println("Final value: " + sharedValue.getX());

        executorService.shutdown();
    }
}
