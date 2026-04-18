
class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(accountHolder + " deposited: $" + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(accountHolder + " withdrew: $" + amount);
        } else {
            System.out.println(accountHolder + ": Insufficient funds.");
        }
    }

    public void displayBalance() {
        System.out.println("Final Balance for " + accountHolder + ": $" + balance);
    }
}


public class Main {
    public static void main(String[] args) {
    
        BankAccount account1 = new BankAccount("User A", 1000.00);
        BankAccount account2 = new BankAccount("User B", 500.00);

    
        account1.deposit(250.0);
        account1.withdraw(100.0);
        account2.deposit(1000.0);
        account2.withdraw(300.0);

        System.out.println("-------------------------------");

        
        account1.displayBalance();
        account2.displayBalance();
    }
}