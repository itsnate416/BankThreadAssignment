package bankthread;

public class DriverMain {
    public static void main(String[] args) {
        Bank bank = new Bank(500); // Open Bank with $500

        Thread[] threads = new Thread[8];

        // 4 Withdrawals of $100 each
        threads[0] = new ThreadWithdrawal(bank, "Withdrawer1", 100);
        threads[1] = new ThreadWithdrawal(bank, "Withdrawer2", 100);
        threads[2] = new ThreadWithdrawal(bank, "Withdrawer3", 100);
        threads[3] = new ThreadWithdrawal(bank, "Withdrawer4", 100);

        // 4 Deposits of $50 each
        threads[4] = new ThreadDeposit(bank, "Depositor1", 50);
        threads[5] = new ThreadDeposit(bank, "Depositor2", 50);
        threads[6] = new ThreadDeposit(bank, "Depositor3", 50);
        threads[7] = new ThreadDeposit(bank, "Depositor4", 50);

        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }

        // Wait for all threads to finish
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e.getMessage());
            }
        }

        System.out.println("Final Balance: $" + bank.getBalance());
    }
}
