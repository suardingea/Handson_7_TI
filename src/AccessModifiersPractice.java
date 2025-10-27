public class AccessModifiersPractice {
    public static void main(String[] args) {
        // ===== MASALAH DENGAN PUBLIC VARIABLES =====
        System.out.println("=== MASALAH DENGAN PUBLIC VARIABLES ===");
        BadExample bad = new BadExample();
        bad.name = "John";
        bad.age = 30;
        bad.salary = 5000;
        bad.email = "john@example.com";

        System.out.println("Sebelum data dirusak: " + bad);

        // Data bisa dirusak dari luar class
        bad.age = -5; // invalid age
        bad.email = "not-an-email"; // invalid email
        System.out.println("Setelah data dirusak: " + bad);

        // ===== ENCAPSULATION SOLUTION =====
        System.out.println("\n=== ENCAPSULATION SOLUTION ===");
        GoodExample good = new GoodExample("Alice", 28, 7000, "alice@example.com");
        System.out.println("Sebelum update: " + good);

        // Update dengan setter yang valid
        good.setAge(35);
        good.setEmail("alice.new@example.com");
        System.out.println("Setelah update valid: " + good);

        // Update dengan setter yang invalid
        good.setAge(100); // invalid
        good.setEmail("invalid-email"); // invalid

        // ===== ACCESS MODIFIER COMBINATIONS =====
        System.out.println("\n=== ACCESS MODIFIER COMBINATIONS ===");
        AccessModifierDemo demo = new AccessModifierDemo();
        demo.publicMethod();     // Bisa diakses
        demo.defaultMethod();    // Bisa diakses karena sama package
        demo.protectedMethod();  // Bisa diakses karena subclass/package
        // demo.privateMethod(); // Tidak bisa diakses

        System.out.println("Public Field: " + demo.publicField);
        System.out.println("Default Field: " + demo.defaultField);
        System.out.println("Protected Field: " + demo.protectedField);
        // System.out.println(demo.privateField); // Tidak bisa diakses

        // ===== BANK ACCOUNT SECURE DEMO =====
        System.out.println("\n=== BANK ACCOUNT SECURE DEMO ===");
        BankAccountSecure account = new BankAccountSecure("1234567890", 1000, "1234");
        account.deposit(500);
        account.checkBalance("1234");
        account.withdraw(200, "1234");
        account.changePin("1234", "5678");
        account.checkBalance("5678");
    }
}

// ================= CLASS DEFINITIONS =================

// Class dengan public variables - masalah: data mudah dirusak
class BadExample {
    public String name;
    public int age;
    public double salary;
    public String email;

    @Override
    public String toString() {
        return "BadExample{name='" + name + "', age=" + age + ", salary=" + salary + ", email='" + email + "'}";
    }
}

// Class dengan encapsulation dan validation
class GoodExample {
    private String name;
    private int age;
    private double salary;
    private String email;

    public GoodExample(String name, int age, double salary, String email) {
        setName(name);
        setAge(age);
        setSalary(salary);
        setEmail(email);
    }

    // Getter
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getSalary() { return salary; }
    public String getEmail() { return email; }

    // Setter dengan validation
    public void setName(String name) {
        if (name != null && !name.isEmpty()) this.name = name;
        else System.out.println("Invalid name!");
    }

    public void setAge(int age) {
        if (age >= 17 && age <= 65) this.age = age;
        else System.out.println("Invalid age!");
    }

    public void setSalary(double salary) {
        if (salary >= 0) this.salary = salary;
        else System.out.println("Invalid salary!");
    }

    public void setEmail(String email) {
        if (validateEmail(email)) this.email = email;
        else System.out.println("Invalid email!");
    }

    // Business methods
    private boolean validateEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public boolean isRetirementAge() {
        return age >= 60;
    }

    public double calculateTax() {
        return salary * 0.1; // simplifikasi 10%
    }

    @Override
    public String toString() {
        return "GoodExample{name='" + name + "', age=" + age + ", salary=" + salary + ", email='" + email + "'}";
    }
}

// Class bank account dengan encapsulation dan access control
class BankAccountSecure {
    private String accountNumber;
    private double balance;
    private String pin;
    private boolean isLocked = false;

    public BankAccountSecure(String accountNumber, double balance, String pin) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.pin = pin;
    }

    public void deposit(double amount) {
        if (!isValidAmount(amount)) return;
        balance += amount;
        System.out.println("Deposit berhasil: " + amount);
    }

    public void withdraw(double amount, String inputPin) {
        if (!validatePin(inputPin)) return;
        if (!isValidAmount(amount)) return;
        if (amount > balance) {
            System.out.println("Saldo tidak cukup!");
            return;
        }
        balance -= amount;
        System.out.println("Withdraw berhasil: " + amount);
    }

    public void checkBalance(String inputPin) {
        if (!validatePin(inputPin)) return;
        System.out.println("Saldo Anda: " + balance);
    }

    public void changePin(String oldPin, String newPin) {
        if (!validatePin(oldPin)) return;
        pin = newPin;
        System.out.println("PIN berhasil diubah");
    }

    // Read-only
    public String getAccountNumber() { return accountNumber; }
    public boolean getAccountStatus() { return !isLocked; }

    // Private helpers
    private boolean validatePin(String inputPin) {
        if (isLocked) {
            System.out.println("Akun terkunci!");
            return false;
        }
        if (!inputPin.equals(pin)) {
            System.out.println("PIN salah!");
            return false;
        }
        return true;
    }

    private boolean isValidAmount(double amount) {
        if (amount <= 0) {
            System.out.println("Jumlah tidak valid!");
            return false;
        }
        return true;
    }

    private void lockAccount() { isLocked = true; }
}

// Class demo access modifiers
class AccessModifierDemo {
    private String privateField = "Private";
    protected String protectedField = "Protected";
    String defaultField = "Default";
    public String publicField = "Public";

    private void privateMethod() { System.out.println("Private method called"); }
    protected void protectedMethod() { System.out.println("Protected method called"); }
    void defaultMethod() { System.out.println("Default method called"); }
    public void publicMethod() { System.out.println("Public method called"); }

    public void testAccess() {
        System.out.println(privateField);
        System.out.println(protectedField);
        System.out.println(defaultField);
        System.out.println(publicField);

        privateMethod();
        protectedMethod();
        defaultMethod();
        publicMethod();
    }
}