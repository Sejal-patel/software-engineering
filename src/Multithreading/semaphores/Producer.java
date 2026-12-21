package Multithreading.semaphores;

public class Producer implements Runnable {

    private Store store;

    public Producer(Store store) {
        this.store = store;
    }

    // @Override
    // public void run() {
    //     while (true) {
    //         if (store.items.size() < store.getMaxItems()) {
    //             store.addItem(new Object());
    //             System.out.println("Produced an item at - " + store.items.size());
    //         }
    //     }
    // }

    @Override
    public void run() {
        while (true) {
            synchronized (store) {
                if (store.items.size() < store.getMaxItems()) {
                    store.addItem(new Object());
                    System.out.println("Produced an item at - " + store.items.size());
                }
            }
        }
    }
}
