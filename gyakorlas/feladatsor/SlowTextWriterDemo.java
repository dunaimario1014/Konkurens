class SlowTextWriterThread extends Thread {
    private final String text;
    private final long delayMs;

    public SlowTextWriterThread(String text, long delayMs) {
        this.text = text;
        this.delayMs = delayMs;
    }

    @Override
    public void run() {
        // TODO: karakterenként vagy szavanként kiírás Thread.sleep(delayMs) mellett
        for(int i = 0; i < text.length(); i++){
            try{
                Thread.sleep(delayMs);
                System.out.println(text.charAt(i));
            } catch(InterruptedException e){
                break;
            }
        }
    }
}

public class SlowTextWriterDemo {
    public static void main(String[] args) {
        // TODO: lassú szövegíró szál(ak) indítása
        Thread slow = new SlowTextWriterThread("qwertz", 200);
        slow.start();
    }
}