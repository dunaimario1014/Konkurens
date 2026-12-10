import java.util.ArrayList;
import java.util.List;

public class Task05_OddEvenList {
    // 1. megoldás: synchronized (intList) blokkal
    // 2. megoldás: Collections.synchronizedList(new ArrayList<>()) használatával
    private static List<Integer> intList = new ArrayList<>();

    private static class Odd extends Thread {
        @Override
        public void run() {
            for (int i = 1; i <= 100000; i += 2) {
                // TODO: add hozzá i-t az intList-hez szálbiztosan
                synchronized(intList){
                    intList.add(i);
                }
            }
        }
    }

    private static class Even extends Thread {
        @Override
        public void run() {
            for (int i = 2; i <= 100000; i += 2) {
                // TODO: add hozzá i-t az intList-hez szálbiztosan
                synchronized(intList){
                    intList.add(i);
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException{
        Odd odd = new Odd();
        Even even = new Even();

        odd.start();
        even.start();

        // TODO: várd meg mindkét szálat (join())
        odd.join();
        even.join();
        System.out.println("Length of the list: " + intList.size());
    }
}
