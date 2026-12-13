// 10. Multiple Threads and Join Method //
class NumberThread extends Thread {
    private String threadName;

    public NumberThread(String n) {
        threadName = n;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + ": " + i);
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class JoinMain {
    public static void main(String[] args) {
        NumberThread t1 = new NumberThread("Thread1");
        NumberThread t2 = new NumberThread("Thread2");
        NumberThread t3 = new NumberThread("Thread3");

        try {
            t1.start();
            t1.join();

            t2.start();
            t2.join();

            t3.start();
            t3.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("All threads have completed execution.");
    }
}
