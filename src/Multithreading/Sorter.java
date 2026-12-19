package Multithreading;

import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.List;
import java.util.concurrent.Future;

public class Sorter implements Callable<List<Integer>>{

    private List<Integer> arrayToSort;
    private ExecutorService executorService;

    public Sorter(List<Integer> arrayToSort, ExecutorService executorService) {
        this.arrayToSort = arrayToSort;
        this.executorService = executorService;
    }

    public List<Integer> call() throws Exception {
        if (arrayToSort.size() <= 1) return arrayToSort;

        int mid = arrayToSort.size() /2;

        List<Integer> leftArray = arrayToSort.subList(0, mid);
        List<Integer> rightArray = arrayToSort.subList(mid, arrayToSort.size());

        Sorter leftSorter = new Sorter(leftArray, executorService);
        Sorter rightSorter = new Sorter(rightArray, executorService);

        Future<List<Integer>> leftFuture = executorService.submit(leftSorter);
        Future<List<Integer>> rightFuture = executorService.submit(rightSorter);

        List<Integer> leftSorted = leftFuture.get();
        List<Integer> rightSorted = rightFuture.get();

        return merge(leftSorted,rightSorted);

    }

    private List<Integer> merge(List<Integer> leftSorted, List<Integer> rightSorted) {
        List<Integer> merged = new ArrayList<>();
        int i = 0, j = 0;
        while (i < leftSorted.size() && j < rightSorted.size()) {
            if (leftSorted.get(i) <= rightSorted.get(j)) {
                merged.add(leftSorted.get(i));
                i++;
            } else {
                merged.add(rightSorted.get(j));
                j++;
            }
        }
        while (i < leftSorted.size()) {
            merged.add(leftSorted.get(i));
            i++;
        }
        while (j < rightSorted.size()) {
            merged.add(rightSorted.get(j));
            j++;
        }

        return merged;
    }
    
}
