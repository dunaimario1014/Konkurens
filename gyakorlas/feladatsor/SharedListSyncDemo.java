import java.util.ArrayList;
import java.util.List;

public class SharedListSyncDemo {
    private final List<Integer> list = new ArrayList<>();

    public void addItem(int value) {
        synchronized (list) {
            // TODO: elem hozzáadása
            list.add(value);
        }
    }

    public int size(){
        synchronized(list){
            return list.size();
        }
    }

    public static void main(String[] args) {
        // TODO: több szál párhuzamos művelete a listán szinkronizált blokkal
        SharedListSyncDemo lista = new SharedListSyncDemo();
        int threadCount = 4;
        int threadItems = 1000;
        Thread[] threads = new Thread[threadCount];
        for(int i = 0 ; i < trheadCount; i++){
            
        }

    }
}