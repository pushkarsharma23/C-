// 7. Creating Threads Using Runnable Interface //
class Runnable1 implements Runnable {
    @Override
    public void run() {
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(Thread.currentThread().getName() + " (Even): " + i);
        }
    }
}

class Runnable2 implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 20; i += 2) {
            System.out.println(Thread.currentThread().getName() + " (Odd): " + i);
        }
    }
}

public class RunnableMain {
    public static void main(String[] args) {
        
        Runnable evenTask = new Runnable1();
        Runnable oddTask = new Runnable2();

        Thread evenThread = new Thread(evenTask, "Even-Thread");
        Thread oddThread = new Thread(oddTask, "Odd-Thread");

        evenThread.start();
        oddThread.start();
    }
}
