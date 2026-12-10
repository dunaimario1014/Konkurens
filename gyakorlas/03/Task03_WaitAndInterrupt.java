public class Task03_WaitAndInterrupt {

    static class Numbers implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <= 1000; ++i) {
                System.out.print(i + ",");
                // TODO: várj 5 ms-ot (Thread.sleep(5)), InterruptedException esetén lépj ki a ciklusból
                try{
                    Thread.sleep(5);
                } catch(InterruptedException e){
                    System.out.println("Interrupted");
                    break;
                }
            }
        }
    }

    static class NumbersAndNegatedNumbers implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <= 1000; ++i) {
                System.out.print(i + "," + -i + ",");
                // TODO: várj 5 ms-ot (Thread.sleep(5)), InterruptedException esetén lépj ki a ciklusból
                try{
                    Thread.sleep(5);
                } catch(InterruptedException e){
                    System.out.println("Interrupted");
                    break;
                }
            }
        }
    }

    // a) verzió: bevárás join()-nal
    public static void main(String[] args) throws InterruptedException{
        Thread numbers = new Thread(new Numbers());
        Thread numbersAndNegatedNumbers = new Thread(new NumbersAndNegatedNumbers());

        numbers.start();
        numbersAndNegatedNumbers.start();

        // TODO: várd meg mindkét szálat (join()), majd írd ki: "Ready."
        numbers.join();
        numbersAndNegatedNumbers.join();
        System.out.println("Ready.");
    }

    /*
    // b) verzió: megszakítás 1000 ms után (teszteléshez cseréld le a fenti main-t erre)
    public static void main(String[] args) {
        Thread numbers = new Thread(new Numbers());
        Thread numbersAndNegatedNumbers = new Thread(new NumbersAndNegatedNumbers());

        numbers.start();
        numbersAndNegatedNumbers.start();

        // TODO: aludj 1000 ms-ot, majd hívd meg mindkét szálra az interrupt() metódust
    }
    */
}
