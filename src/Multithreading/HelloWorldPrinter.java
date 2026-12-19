package Multithreading;

public class HelloWorldPrinter implements Runnable{
    @Override
    public void run() {
        // System.out.println("Hellow World - Thread name : " + Thread.currentThread().getName());
        print();
    }

    public void print() {
        System.out.println("Hellow World - Thread name : " + Thread.currentThread().getName());
    }
}
