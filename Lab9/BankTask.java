import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

class Account {
    private final int id;
    private long balance;

    public Account(int id, long initialBalance) {
        this.id = id;
        this.balance = initialBalance;
    }

    public int getId() { return id; }

    public synchronized long getBalance() { return balance; }
    public synchronized void withdraw(long amount) { balance -= amount; }
    public synchronized void deposit(long amount) { balance += amount; }
}

class Bank {
    public void transfer(Account from, Account to, long amount) {
        if (from == to) return;

        Account firstLock = from.getId() < to.getId() ? from : to;
        Account secondLock = from.getId() < to.getId() ? to : from;

        synchronized (firstLock) {
            synchronized (secondLock) {
                if (from.getBalance() >= amount) {
                    from.withdraw(amount);
                    to.deposit(amount);
                }
            }
        }
    }
}

public class BankTask {
    public static void main(String[] args) throws InterruptedException {
        int numAccounts = 100;
        int numThreads = 1000;
        Bank bank = new Bank();
        List<Account> accounts = new ArrayList<>();
        long initialTotal = 0;

        for (int i = 0; i < numAccounts; i++) {
            long balance = ThreadLocalRandom.current().nextLong(100, 10000);
            accounts.add(new Account(i, balance));
            initialTotal += balance;
        }

        System.out.println("Початкова сума в банку: " + initialTotal);

        Thread[] threads = new Thread[numThreads];
        for (int i = 0; i < numThreads; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 100; j++) {
                    Account from = accounts.get(ThreadLocalRandom.current().nextInt(numAccounts));
                    Account to = accounts.get(ThreadLocalRandom.current().nextInt(numAccounts));
                    long amount = ThreadLocalRandom.current().nextLong(1, 500);
                    bank.transfer(from, to, amount);
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        long finalTotal = 0;
        for (Account acc : accounts) {
            finalTotal += acc.getBalance();
            if (acc.getBalance() < 0) {
                System.out.println("ПОМИЛКА: Від'ємний баланс на рахунку " + acc.getId());
            }
        }

        System.out.println("Кінцева сума в банку: " + finalTotal);
        System.out.println("Сума збережена: " + (initialTotal == finalTotal));
    }
}