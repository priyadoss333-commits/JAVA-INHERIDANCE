class BankAccount {
    long accountNumber;
    String holderName;
    double balance;

    BankAccount(long accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    BankAccount(BankAccount b) {
        accountNumber = b.accountNumber;
        holderName = b.holderName;
        balance = b.balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    SavingsAccount(BankAccount b, double interestRate, double minimumBalance) {
        super(b);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected");
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest Added: " + interest);
    }

    void display() {
        super.display();
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

class Main {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(12345, "Arun", 10000);
        SavingsAccount s1 = new SavingsAccount(b1, 5, 2000);

        s1.display();

        System.out.println("\\nWithdrawal Tests");
        s1.withdraw(3000);
        s1.withdraw(6000);

        s1.creditInterest();

        System.out.println("\\nFinal Account Details");
        s1.display();
    }
}
