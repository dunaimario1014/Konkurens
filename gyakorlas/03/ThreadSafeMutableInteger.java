public class ThreadSafeMutableInteger {
    private int value;

    public ThreadSafeMutableInteger(int initialValue) {
        this.value = initialValue;
    }

    public ThreadSafeMutableInteger() {
    }

    public final synchronized int get() {
        // TODO
        return value;
    }

    public final synchronized void set(int newValue) {
        // TODO
        value = newValue;
    }

    public final synchronized int getAndIncrement() {
        // TODO
        return value++;
    }

    public final synchronized int getAndDecrement() {
        // TODO
        return value--;
    }

    public final synchronized int getAndAdd(int delta) {
        // TODO
        int current = value;
        value += delta;
        return current;
    }

    public final synchronized int incrementAndGet() {
        // TODO
        return ++value;
    }

    public final synchronized int decrementAndGet() {
        // TODO
        return --value;
    }

    public final synchronized int addAndGet(int delta) {
        // TODO
        value += delta;
        return value;
    }
}
