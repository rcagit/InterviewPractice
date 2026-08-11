package thread;

import java.util.concurrent.CountDownLatch;

public class PrintInOrder {
    public static void main(String[] args) {
        Foo foo = new Foo();

        Runnable printFirst = () -> System.out.print("first");
        Runnable printSecond = () -> System.out.print("second");
        Runnable printThird = () -> System.out.print("third");

        // Start threads in REVERSE order (3 -> 2 -> 1)
        Thread thread3 = new Thread(() -> {
            try {
                foo.third(printThird);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread thread2 = new Thread(() -> {
            try {
                foo.second(printSecond);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread thread1 = new Thread(() -> {
            try {
                foo.first(printFirst);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Threads start out-of-order, but execution order is enforced
        thread3.start();
        thread2.start();
        thread1.start();
    }
}


class Foo {
    // Latches act as thread gates initialized with a count of 1
    private final CountDownLatch latch1 = new CountDownLatch(1);
    private final CountDownLatch latch2 = new CountDownLatch(1);

    public Foo() {}

    public void first(Runnable printFirst) throws InterruptedException {
        // printFirst.run() outputs "first"
        printFirst.run();

        // Signal Thread 2 that first() is complete
        latch1.countDown();
    }

    public void second(Runnable printSecond) throws InterruptedException {
        // Wait until latch1 count becomes 0 (when first() calls countDown())
        latch1.await();

        // printSecond.run() outputs "second"
        printSecond.run();

        // Signal Thread 3 that second() is complete
        latch2.countDown();
    }

    public void third(Runnable printThird) throws InterruptedException {
        // Wait until latch2 count becomes 0 (when second() calls countDown())
        latch2.await();

        // printThird.run() outputs "third"
        printThird.run();
    }
}