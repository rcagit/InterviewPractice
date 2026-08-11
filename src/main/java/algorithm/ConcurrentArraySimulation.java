package algorithm;

import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ConcurrentArraySimulation {

    // Main wrapper class holding the shared array and locks
    public static class ConcurrentArraySwapper {
        private final int[] array;
        private final Lock[] locks;

        public ConcurrentArraySwapper(int size) {
            this.array = new int[size];
            this.locks = new ReentrantLock[size];
            for (int i = 0; i < size; i++) {
                this.locks[i] = new ReentrantLock();
                this.array[i] = i; // Populate with initial values equal to indices
            }
        }

        public void swap(int indexA, int indexB) {
            if (indexA == indexB) return;

            // Enforce global lock ordering to eliminate deadlocks
            int first = Math.min(indexA, indexB);
            int second = Math.max(indexA, indexB);

            locks[first].lock();
            locks[second].lock();

            try {
                System.out.println(Thread.currentThread().getName()
                        + " started swapping indices " + indexA + " and " + indexB);

                // Simulate some work inside the critical section
                Thread.sleep(100);

                int temp = array[first];
                array[first] = array[second];
                array[second] = temp;

                System.out.println(Thread.currentThread().getName()
                        + " finished swapping indices " + indexA + " and " + indexB);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                locks[second].unlock();
                locks[first].unlock();
            }
        }

        public void printArray() {
            System.out.println("Current Array: " + Arrays.toString(array));
        }
    }

    public static void main(String[] args) {
        // Create a shared array of size 5 (Indices 0, 1, 2, 3, 4)
        ConcurrentArraySwapper swapper = new ConcurrentArraySwapper(5);

        System.out.println("Initial State:");
        swapper.printArray();
        System.out.println("----------------------------------------");

        // Thread pool to run tasks concurrently
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Task 1: Wants to swap indices 0 and 1
        Runnable task1 = () -> swapper.swap(0, 1);

        // Task 2: Wants to swap indices 3 and 4 (Runs in parallel with Task 1)
        Runnable task2 = () -> swapper.swap(3, 4);

        // Task 3: Competes for index 1, wants to swap indices 1 and 2
        // This will block until Task 1 releases lock 1
        Runnable task3 = () -> swapper.swap(1, 2);

        // Submit tasks to the executor
        executor.submit(task1);
        executor.submit(task2);
        executor.submit(task3);

        // Gracefully shut down the executor pool
        executor.shutdown();
        try {
            if (executor.awaitTermination(5, TimeUnit.SECONDS)) {
                System.out.println("----------------------------------------");
                System.out.println("Final State:");
                swapper.printArray();
            }
        } catch (InterruptedException e) {
            System.err.println("Simulation interrupted.");
        }
    }
}

