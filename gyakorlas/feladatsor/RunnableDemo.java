class CounterTask implements Runnable {
    private final String name;

    public CounterTask(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        // TODO: számláló futtatása
        for(int i = 0; i < 10; i++){
            System.out.println(name + ":" + i);
        }
    }
}

public class RunnableDemo {
    public static void main(String[] args) {
        // TODO: Thread t = new Thread(new CounterTask(...)); t.start();
        Thread t1 = new Thread(new CounterTask("asder"));
        Thread t2 = new Thread(() -> {
            for(int i = 0; i < 10; i++){
                System.out.println("qweras:" + i);
            }
        });
        t1.start();
        t2.start();
    }
}