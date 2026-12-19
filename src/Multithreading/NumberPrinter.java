package Multithreading;

public class NumberPrinter implements Runnable{
    private int x;

    public NumberPrinter(int x) {
        this.x = x;
    }

    @Override
    public void run() {
        System.out.println("Number -" + this.x + "- Thread name : " + Thread.currentThread().getName());
    }

}
