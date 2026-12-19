package Multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Client {
    
    public static void main(String[] args) {
        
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

        ExecutorService ex = Executors.newFixedThreadPool(5);
        
        for (int i = 1; i <= 10; i++) {

            NumberPrinter numberPrinter = new NumberPrinter(i);
            ex.submit(numberPrinter);
        }
        ex.shutdown(); // once all the tasks are submitted, shutdown the executor service. otherwise the program will not terminate.
    }   
}
