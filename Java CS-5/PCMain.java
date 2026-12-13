// 9. Thread Communication – Producer and Consumer //
class SharedBuffer {
    private int data;
    private boolean isProduced = false; 

    public synchronized void produce(int value) {
        try {
            while (isProduced) {
                wait();
            }
            data = value;
            isProduced = true;
            System.out.println("Produced: " + data);
            notify();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    public synchronized void consume() {
        try {
            while (!isProduced) {
                wait();
            }
            System.out.println("Consumed: " + data);
            isProduced = false;
            notify();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

class Producer extends Thread {
    SharedBuffer buffer;

    Producer(SharedBuffer b) {
        buffer = b;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            buffer.produce(i);
        }
    }
}

class Consumer extends Thread {
    SharedBuffer buffer;

    Consumer(SharedBuffer b) {
        buffer = b;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            buffer.consume();
        }
    }
}

public class PCMain {
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer();

        Producer p = new Producer(buffer);
        Consumer c = new Consumer(buffer);

        p.start();
        c.start();
    }
}

