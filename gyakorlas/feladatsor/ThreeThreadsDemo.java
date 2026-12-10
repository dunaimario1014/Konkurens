class WorkerThread extends Thread {
    private final String label;

    public WorkerThread(String label) {
        this.label = label;
    }

    @Override
    public void run() {
        // TODO: ciklus vagy üzenet kiírása a label segítségével
        for(int i = 0; i< 100; i++){
            System.out.println(label);
        }
    }
}

public class ThreeThreadsDemo {
    public static void main(String[] args) {
        // TODO: 3 szál példányosítása és indítása
        Thread work1 = new WorkerThread("kozod");
        Thread work2 = new WorkerThread("nem");
        Thread work3 = new WorkerThread("en");
        work1.start();
        work2.start();
        work3.start();
    }
}