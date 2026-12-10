public class ThreadSafeMutableIntArray {
    private final int[] elements;
    private final Object[] locks;

    public final int length;

    public ThreadSafeMutableIntArray(int capacity) {
        elements = new int[capacity];
        locks = new Object[capacity];
        length = elements.length;
        // TODO: inicializáld a locks tömb minden elemét egy-egy new Object()-tel
        for(int i = 0; i < capacity; i++){
            locks[i] = new Object();
        }
    }

    public final int get(int index) {
        // TODO: szinkronizálj a locks[index] objektumon és add vissza elements[index]-et
        synchronized(locks[index]){
            return elements[index];
        }
    }

    public final void set(int index, int newValue) {
        // TODO: szinkronizálj a locks[index] objektumon és állítsd be elements[index]-et
        synchronized(locks[index]){
            elements[index] = newValue;
        }
    }
}
