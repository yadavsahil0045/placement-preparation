class BankAccount {
    double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Insufficient funds");
        }
    }
}

class SavingsAccount extends BankAccount {

    public SavingsAccount(double initialBalance) {
        super(initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount < 100) {
            System.out.println("Error: Balance cannot fall below 100rs");
        } else {
            super.withdraw(amount);
        }
    }
}

public class p3 {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount(200);
        sa.withdraw(50);  // Success
        sa.withdraw(60);  // Blocked (would leave 90)
    }
}