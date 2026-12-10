class BlockSynchronizedCounter {
    private int count = 0;
    private final Object lock = new Object();

    public void increment() {
        synchronized (lock) {
            // TODO: kritikus szakasz
            count++;
        }
    }

    public int getCount() {
        synchronized (lock) {
            return count;
        }
    }
}

public class SyncBlocksDemo {
    public static void main(String[] args) throws InterruptedException {
        BlockSynchronizedCounter counter = new BlockSynchronizedCounter();
        int threadCount = 4;
        int incrementsPerThread = 100_000;

        Thread[] threads = new Thread[threadCount];
        for (int i = 0; i < threadCount; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < incrementsPerThread; j++) {
                    counter.increment();
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Várt: " + (threadCount * incrementsPerThread));
        System.out.println("Kapott: " + counter.getCount());
    }
}