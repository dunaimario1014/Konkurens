class PrintStringThread extends Thread {
    // TODO: 1. körben szinkronizáció nélkül, majd tedd szinkronizálttá
    // (1. megoldás: private static synchronized void fakePrint(String s)
    //  2. megoldás: synchronized (System.out) blokk a run()-ban)
    private static synchronized void fakePrint(String s) {
        for (int i = 0; i < s.length(); ++i) {
            System.out.print(s.charAt(i));
        }
    }

    PrintStringThread(String s) {
        super(s);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 100000; ++i) {
            synchronized(System.out){
                fakePrint(getName() + " " + i + ", ");
            }
        }
    }
}

public class Task04_PrintStringSync {
    public static void main(String[] args) {
        String[] array = {"hello", "world", "other"};
        for (String s : array) {
            PrintStringThread pst = new PrintStringThread(s);
            pst.start();
        }
    }
}
