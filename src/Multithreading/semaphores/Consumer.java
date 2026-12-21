package Multithreading.semaphores;

public class Consumer implements Runnable {
    private Store store;

    public Consumer(Store store) {
        this.store = store;
    }

    // @Override
    // public void run() {
    //     while (true) {
    //         if (store.items.size() > 0) {
    //             store.removeItem();
    //             System.out.println("Consumed an item at - " + store.items.size());
    //         }
    //     }
    // }

    @Override
    public void run() {
        while (true) {
            synchronized (store) {
                if (store.items.size() > 0) {
                    store.removeItem();
                    System.out.println("Consumed an item at - " + store.items.size());
                }
            }
        }
    }
}
