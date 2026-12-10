public class RestartInterruptedThreadDemo {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            // TODO: munka vagy megszakítás
            for(int i = 0; i < 100; i++){
                try{
                    Thread.sleep(1000);
                    System.out.println(i);
                } catch(InterruptedException e){
                    System.out.println("Interrupted");
                    break;
                }
            }
        });
        t.start();
        t.interrupt();
        t.start();
        // TODO: vizsgáld meg, mi történik, ha ugyanazon a Thread példányon újra start()-ot hívsz
    }
}