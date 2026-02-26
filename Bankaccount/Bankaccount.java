import java.util.Scanner;

interface Transaction {
    void deposit(double amount);
    void withdraw(double amount);
}

abstract class BankAccount implements Transaction {
    int accNo;
    String name;
    double balance;

    BankAccount(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    void display() {
        System.out.println(accNo + " " + name + " " + balance);
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance)
            balance -= amount;
        else
            System.out.println("Insufficient Balance");
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }
}

public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();

        BankAccount[] accounts = new BankAccount[n];

        for (int i = 0; i < n; i++) {
            System.out.println("1.Savings  2.Current");
            int type = sc.nextInt();

            System.out.print("Account Number: ");
            int accNo = sc.nextInt();

            sc.nextLine();
            System.out.print("Holder Name: ");
            String name = sc.nextLine();

            System.out.print("Initial Balance: ");
            double bal = sc.nextDouble();

            if (type == 1)
                accounts[i] = new SavingsAccount(accNo, name, bal);
            else
                accounts[i] = new CurrentAccount(accNo, name, bal);

            System.out.print("Deposit Amount: ");
            accounts[i].deposit(sc.nextDouble());

            System.out.print("Withdraw Amount: ");
            accounts[i].withdraw(sc.nextDouble());
        }

        System.out.println("Account Details");
        for (int i = 0; i < n; i++)
            accounts[i].display();

        sc.close();
    }
}