class Numbers implements Runnable {
    @Override
    public void run() {
        // TODO: 1-től 100 000-ig írd ki: i + ","
        for(int i=1; i < 100_000; i++){
            System.out.println(i + ", ");
        }
    }
}

class NumbersAndNegatedNumbers implements Runnable {
    @Override
    public void run() {
        // TODO: 1-től 100 000-ig írd ki: i + "," + -i + ","
        for(int i=1; i < 100_000; i++){
            System.out.println(i + ", " + -i + ",");
        } 
    }
}

public class Task02_NumbersRunnable {
    public static void main(String[] args) {
        Thread numbers = new Thread(new Numbers());
        Thread numbersAndNegatedNumbers = new Thread(new NumbersAndNegatedNumbers());

        // TODO: indítsd el mindkét szálat
        numbers.start();
        numbersAndNegatedNumbers.start();
    }
}
