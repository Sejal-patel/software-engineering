package Multithreading.semaphores;

import java.util.concurrent.ConcurrentLinkedDeque;

public class Store {
    
    int maxItems = 5; // Maximum number of items the store can hold
    // List<Object> items; // not thread safe - leads to race condition
    ConcurrentLinkedDeque<Object> items;

    public Store(int maxItems) {
        this.maxItems = maxItems;
        this.items = new ConcurrentLinkedDeque<>();
    }

    public int getMaxItems() {
        return maxItems;
    }

    public void setMaxItems(int maxItems) {
        this.maxItems = maxItems;
    }

    public void addItem(Object item) {
        items.add(item);
    }

    public void removeItem() {
        items.remove();
    }

    public ConcurrentLinkedDeque<Object> getItems() {
        return items;
    }

}
