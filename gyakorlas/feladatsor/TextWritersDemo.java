class TextWriterThread extends Thread {
    private final String text;
    private final int repeatCount;

    public TextWriterThread(String text, int repeatCount) {
        this.text = text;
        this.repeatCount = repeatCount;
    }

    @Override
    public void run() {
        // TODO: szöveg kiírása repeatCount alkalommal
        for(int i = 0; i < repeatCount; i++){
            System.out.println(text);
        }
    }
}

public class TextWritersDemo {
    public static void main(String[] args) {
        // TODO: több szövegíró szál indítása
        Thread text1 = new TextWriterThread("asd", 10);
        Thread text2 = new TextWriterThread("qwe", 10);
        Thread text3 = new TextWriterThread("íyx", 10);
        text1.start();
        text2.start();
        text3.start();
    }
}