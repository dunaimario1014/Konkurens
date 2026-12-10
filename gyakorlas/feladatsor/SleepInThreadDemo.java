public class SleepInThreadDemo {
    public static void main(String[] args) {
        Thread worker = new Thread(() -> {
            try {
                // TODO: várakozás Thread.sleep(...) hívással és InterruptedException kezelése
                for(int i = 0; i < 10000000; i++){
                    System.out.println("asd");
                }
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // TODO: megszakítás kezelése
                System.out.println("Interrupted.");
                
            }
        });
        worker.start();
        worker.interrupt();
    }
}