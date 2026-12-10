class FirstThread extends Thread {
    @Override
    public void run() {
        for(int i = 0; i< 100; i++){
            System.out.println("ASD " + i);
        }
    }
}

public class FirstThreadsDemo {
    public static void main(String[] args) {
        // TODO: szál(ak) létrehozása és start() hívása
        Thread szal1 = new FirstThread();
        szal1.start();
    }
}