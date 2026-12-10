public class JoinDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            // TODO: szimulált munka
            for(int i = 0; i < 10; i++){
                System.out.println("asdyxc");
            }
        });
        Thread t2 = new Thread(() -> {
            // TODO: szimulált munka
            for(int i = 0; i < 10; i++){
                System.out.println("qweqrasd");
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        // TODO: t1.join(); t2.join();
        System.out.println("Minden szál befejezte.");
    }
}