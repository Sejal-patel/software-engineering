package Multithreading;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {
    
    public static void main(String[] args) throws ExecutionException, InterruptedException{
        
        System.out.println("Multithreading Client Started");
        System.out.println("Hellow World - Thread name : " + Thread.currentThread().getName());

        // HelloWorldPrinter printer = new HelloWorldPrinter(); // this is a task object which will be executed by a thread.
        // Thread t1 = new Thread(printer); // create a new thread with the task object.
        // t1.start(); // start the new thread which will execute the run() method of the task object.

        // Thread t2 = new Thread(printer); // create another thread with the same task object.
        // t2.start(); // this will print hellow world second time.

        // for (int i = 1; i < 5; i++) {

        //     NumberPrinter numberPrinter = new NumberPrinter(i); // create a new task object with the current number
        //     Thread t = new Thread(numberPrinter);
        //     t.start();
        // }

        // ExecutorService fixedEx = Executors.newFixedThreadPool(5);
        // for (int i = 1; i <= 100000; i++) {

        //     NumberPrinter numberPrinter = new NumberPrinter(i);
        //     fixedEx.execute(numberPrinter);
        // }
        // fixedEx.shutdown(); // once all the tasks are submitted, shutdown the executor service. otherwise the program will not terminate.

        // ExecutorService cachedEx = Executors.newCachedThreadPool();
        // for (int i = 1; i <= 100000; i++) {
        //     NumberPrinter numberPrinter = new NumberPrinter(i);
        //     cachedEx.execute(numberPrinter);
        // }
        // cachedEx.shutdown();

        // ExecutorService ex = Executors.newFixedThreadPool(5);
        // NumberMultiplier numberMultiplier = new NumberMultiplier(6);
        // Future<Integer> future = ex.submit(numberMultiplier);
        // System.out.println("Submitted NumberMultiplier task to executor service");
        // int result = future.get(); // this will block the main thread until the result is available
        // System.out.println("Result: " + result);
        // ex.shutdown();

        List<Integer> arrayToSort = List.of(5, 3, 8, 1, 2); // example array to sort
        ExecutorService ex = Executors.newCachedThreadPool();
        Sorter sorter = new Sorter(arrayToSort, ex);

        Future<List<Integer>> sortedFuture = ex.submit(sorter);

        List<Integer> sortedArray = sortedFuture.get();
        System.out.println("Sorted Array: " + sortedArray);
        ex.shutdown();


    }   
}
