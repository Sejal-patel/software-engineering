package Multithreading.semaphores.homework;

import java.util.List;
import java.util.concurrent.Callable;

public class ArraySum implements Callable<Long>{

    private List<Integer> array;
    private int start;
    private int end;

    public ArraySum(List<Integer> array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    public Long call() throws Exception {
        long sum = 0L;
        for (int i = start; i < end; i++) {
            sum += array.get(i);
        }
        return sum;
    }

    
}
