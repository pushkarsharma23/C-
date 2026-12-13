// 8. Synchronization – Bank Account //
class BankAccount {
    int balance = 10000;

    synchronized void withdraw(int amount) {
        if (balance >= amount) {
            System.out.println(Thread.currentThread().getName() + " is withdrawing Rs." + amount);
            balance = balance - amount;
            System.out.println("Withdrawal successful! Balance left: Rs." + balance);
        } else {
            System.out.println(Thread.currentThread().getName() + " failed: Insufficient balance (Rs." + balance + ")");
        }
    }
}

class CustomerThread extends Thread {
    BankAccount account;

    CustomerThread(BankAccount a) {
        account = a;
    }

    public void run() {
        account.withdraw(7000);
    }
}

public class BankMain {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        CustomerThread t1 = new CustomerThread(account);
        CustomerThread t2 = new CustomerThread(account);

        t1.setName("Thread 1");
        t2.setName("Thread 2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Remaining Balance: Rs. " + account.balance);
    }
}

