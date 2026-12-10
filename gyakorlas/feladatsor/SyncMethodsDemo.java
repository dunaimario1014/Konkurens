class SynchronizedCounter {
    private int count = 0;

    public synchronized void increment() {
        // TODO: számláló növelése
        count+=1;
    }

    public synchronized int getCount() {
        return count;
    }
}

public class SyncMethodsDemo {
    public static void main(String[] args) throws InterruptedException {
        SynchronizedCounter counter = new SynchronizedCounter();
        // TODO: több szál indítása, amelyek hívják az increment()-et, majd join() és kiírás
        Thread t1 = new Thread(() -> {
            for(int i = 0; i < 100; i++){
                counter.increment();
            }
        });
        Thread t2 = new Thread(() -> {
            for(int i = 0; i < 100; i++){
                counter.increment();
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(counter.getCount());
    }
}