package bankthread;

public class Bank {
    private double balance;

    public Bank(double initialBalance) {
        this.balance = initialBalance;
    }

    public synchronized void withdraw(String name, double amount) {
        if (balance >= amount) {
            System.out.println(name + " is withdrawing $" + amount);
            balance -= amount;
            System.out.println("Balance after " + name + "'s withdrawal: $" + balance);
        } else {
            System.out.println(name + " attempted to withdraw $" + amount + " but insufficient balance.");
        }
    }

    public synchronized void deposit(String name, double amount) {
        System.out.println(name + " is depositing $" + amount);
        balance += amount;
        System.out.println("Balance after " + name + "'s deposit: $" + balance);
    }

    public double getBalance() {
        return balance;
    }
}
