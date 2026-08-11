package thread;

import java.util.Set;

public class FindForkJoinThreads {
    public static void main(String[] args) {
        // Trigger the common pool so threads are initialized
        java.util.concurrent.ForkJoinPool.commonPool().submit(() -> {});

        // Get all active threads in the current JVM
        Set<Thread> threadSet = Thread.getAllStackTraces().keySet();

        System.out.println("Active ForkJoinPool Common Threads:");
        for (Thread thread : threadSet) {
            // Filter by the default naming convention prefix
            if (thread.getName().startsWith("ForkJoinPool.commonPool-worker-")) {
                System.out.printf("Thread Name: %s | ID: %d | State: %s%n",
                        thread.getName(), thread.getId(), thread.getState());
            }
        }
    }
}
