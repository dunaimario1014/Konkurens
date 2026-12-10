public class InterruptSleepingThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread sleeper = new Thread(() -> {
            try {
                System.out.println("Alszom...");
                Thread.sleep(10_000);
                System.out.println("Felébredtem.");
            } catch (InterruptedException e) {
                System.out.println("Megszakítva várakozás közben!");
            }
        });

        sleeper.start();
        Thread.sleep(1000);
        // TODO: sleeper.interrupt();
        sleeper.interrupt();
    }
}