class HelloThread extends Thread {
    @Override
    public void run() {
        // TODO: 1-től 100 000-ig írd ki: "hello " + i + ", "
        for(int i=1; i< 100_000; i++){
            System.out.println("hello" + i + ", ");
        }
    }
}

class WorldThread extends Thread {
    @Override
    public void run() {
        // TODO: 1-től 100 000-ig írd ki: "world " + i + ", "
        for(int i=1; i< 100_000; i++){
            System.out.println("world" + i + ", ");
        }
    }
}

class OtherThread extends Thread {
    @Override
    public void run() {
        // TODO: 1-től 100 000-ig írd ki: "other " + i + ", "    
        for(int i=1; i< 100_000; i++){
            System.out.println("other" + i + ", ");
        }
    }
}

public class Task01_GreetingThreads {
    public static void main(String[] args) {
        HelloThread helloThread = new HelloThread();
        WorldThread worldThread = new WorldThread();
        OtherThread otherThread = new OtherThread();

        // TODO: indítsd el a három szálat párhuzamosan (start())
        helloThread.start();
        worldThread.start();
        otherThread.start();
    }
}
