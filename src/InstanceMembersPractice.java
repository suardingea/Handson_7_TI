import java.util.ArrayList;
import java.util.Date;
import java.util.Random;

public class InstanceMembersPractice {
    public static void main(String[] args) {
        System.out.println("=== INSTANCE VARIABLES BASICS ===");

        // Buat 3 object BankAccount dengan data berbeda
        BankAccount acc1 = new BankAccount("Maria", "Savings", 500000);
        BankAccount acc2 = new BankAccount("Anna", "Checking", 1000000);
        BankAccount acc3 = new BankAccount("Sinta", "Savings", 750000);

        // Tampilkan saldo masing-masing
        acc1.displayBalance();
        acc2.displayBalance();
        acc3.displayBalance();

        // Transaksi masing-masing account
        acc1.deposit(200000);
        acc2.withdraw(150000);
        acc3.deposit(50000);

        // Tunjukkan bahwa perubahan satu object tidak memengaruhi lainnya
        System.out.println("\n=== Setelah transaksi ===");
        acc1.displayBalance();
        acc2.displayBalance();
        acc3.displayBalance();

        // ===== INSTANCE METHODS ADVANCED =====
        System.out.println("\n=== INSTANCE METHODS ADVANCED ===");
        acc1.calculateInterest(0.05);
        acc2.calculateInterest(0.03);

        System.out.println(acc1.getAccountStatus());
        System.out.println(acc2.getAccountStatus());

        // ===== METHOD INTERACTION =====
        System.out.println("\n=== METHOD INTERACTION ===");
        acc1.activateAccount().deposit(100000).withdraw(50000).displayBalance();

        // ===== OBJECT COLLABORATION =====
        System.out.println("\n=== OBJECT COLLABORATION ===");

        acc1.transfer(acc3, 200000);

        acc1.printStatement();
        acc3.printStatement();
    }
}

// ===== CLASS DEFINITIONS =====
class BankAccount {
    private static int nextAccountNumber = 1001;
    private int accountNumber;
    private String accountHolderName;
    private String accountType;
    private double balance;
    private boolean isActive;
    private ArrayList<Transaction> transactions;

    // Constructor
    public BankAccount(String accountHolderName, String accountType, double initialBalance) {
        this.accountNumber = nextAccountNumber++;
        this.accountHolderName = accountHolderName;
        this.accountType = accountType;
        this.balance = initialBalance;
        this.isActive = true;
        this.transactions = new ArrayList<>();
        addTransaction("CREATE", initialBalance, "Akun baru dibuat");
    }

    // Instance Methods
    public BankAccount deposit(double amount) {
        if (!isActive) {
            System.out.println("Akun " + accountNumber + " tidak aktif. Deposit gagal.");
            return this;
        }
        if (amount <= 0) {
            System.out.println("Jumlah deposit harus lebih besar dari 0.");
            return this;
        }
        balance += amount;
        addTransaction("DEPOSIT", amount, "Setoran berhasil");
        return this; // untuk chaining
    }

    public BankAccount withdraw(double amount) {
        if (!canWithdraw(amount)) {
            System.out.println("Penarikan gagal untuk akun " + accountNumber);
            return this;
        }
        balance -= amount;
        addTransaction("WITHDRAW", amount, "Penarikan berhasil");
        return this;
    }

    public void transfer(BankAccount target, double amount) {
        if (!canWithdraw(amount)) {
            System.out.println("Transfer gagal: saldo tidak cukup di akun " + accountNumber);
            return;
        }
        this.withdraw(amount);
        target.deposit(amount);
        addTransaction("TRANSFER", amount, "Transfer ke akun " + target.accountNumber);
    }

    public double getBalance() {
        return balance;
    }

    public void displayBalance() {
        System.out.println("Akun #" + accountNumber + " (" + accountHolderName + "): Rp" + balance);
    }

    public void calculateInterest(double rate) {
        double interest = balance * rate;
        deposit(interest);
        System.out.println("Bunga sebesar " + (rate * 100) + "% ditambahkan ke akun " + accountNumber);
    }

    public boolean canWithdraw(double amount) {
        return isActive && amount > 0 && balance >= amount;
    }

    public String getAccountStatus() {
        return "Akun #" + accountNumber + " milik " + accountHolderName +
                " [" + (isActive ? "AKTIF" : "NON-AKTIF") + "]";
    }

    public BankAccount activateAccount() {
        isActive = true;
        addTransaction("ACTIVATE", 0, "Akun diaktifkan");
        return this;
    }

    public BankAccount deactivateAccount() {
        isActive = false;
        addTransaction("DEACTIVATE", 0, "Akun dinonaktifkan");
        return this;
    }

    public void printStatement() {
        System.out.println("\n=== Mutasi Akun #" + accountNumber + " - " + accountHolderName + " ===");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
        System.out.println("Saldo akhir: Rp" + balance);
    }

    private void addTransaction(String type, double amount, String desc) {
        transactions.add(new Transaction(type, amount, desc));
    }
}

// ===== CLASS TRANSACTION =====
class Transaction {
    private static int counter = 1;
    private int transactionId;
    private String type;
    private double amount;
    private Date timestamp;
    private String description;

    public Transaction(String type, double amount, String description) {
        this.transactionId = counter++;
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.timestamp = new Date();
    }

    @Override
    public String toString() {
        return "[" + transactionId + "] " + type + " Rp" + amount + " (" + description + ") @ " + timestamp;
    }
}

// ===== CLASS CUSTOMER =====
class Customer {
    private static int nextId = 1;
    private int customerId;
    private String name;
    private String phone;
    private String email;
    private ArrayList<BankAccount> accounts;

    public Customer(String name, String phone, String email) {
        this.customerId = nextId++;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(BankAccount acc) {
        accounts.add(acc);
    }

    public void showAccounts() {
        System.out.println("Akun milik " + name + ":");
        for (BankAccount acc : accounts) {
            acc.displayBalance();
        }
    }
}
