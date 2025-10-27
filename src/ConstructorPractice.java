import java.time.LocalDate;
import java.time.Period;

public class ConstructorPractice {
    public static void main(String[] args) {
        System.out.println("=== DEFAULT VS CUSTOM CONSTRUCTOR ===");

        // Default constructor dari SimpleClass (otomatis dibuat oleh Java)
        SimpleClass s1 = new SimpleClass();
        s1.message = "Object dibuat dengan default constructor";
        System.out.println(s1.message);

        // Custom constructor dari Product
        Product p1 = new Product("P001", "Laptop", "Laptop Gaming", 15000000, "Elektronik", 5, "Asus Indonesia");
        p1.displayProductInfo();

        System.out.println("\n=== CONSTRUCTOR OVERLOADING ===");

        // Berbagai cara membuat object Product
        Product p2 = new Product("P002", "Mouse", 250000);
        Product p3 = new Product(); // Default constructor
        Product p4 = new Product(p1); // Copy constructor

        p2.displayProductInfo();
        p3.displayProductInfo();
        p4.displayProductInfo();

        System.out.println("\n=== KEYWORD THIS ===");

        // Demonstrasi this dalam constructor dan method
        p2.updateStock(10);
        p2.applyDiscount(10);
        System.out.println("Produk " + p2.name + " tersedia: " + p2.isAvailable());

        System.out.println("\n=== CONSTRUCTOR CHAINING ===");

        Employee e1 = new Employee("E001", "Ana", "Manullang");
        Employee e2 = new Employee("E002", "Ardin", "Gea", "Teknologi", "Engineer", 8500000, LocalDate.of(2021, 5, 10));

        e1.getEmployeeInfo();
        e2.getEmployeeInfo();

        e2.giveRaise(10);
        e2.getEmployeeInfo();

        System.out.println("\n=== INITIALIZATION ORDER ===");

        InitializationDemo demo = new InitializationDemo();
    }
}

// ===== CLASS 1: SIMPLE CLASS (tanpa constructor kustom) =====
class SimpleClass {
    String message;
    // Karena tidak ada constructor didefinisikan,
    // Java otomatis menyediakan default constructor kosong.
}

// ===== CLASS 2: PRODUCT =====
class Product {
    String productId;
    String name;
    String description;
    double price;
    String category;
    int inStock;
    String supplier;

    // Constructor 1: Full parameters
    public Product(String productId, String name, String description, double price,
                   String category, int inStock, String supplier) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.inStock = inStock;
        this.supplier = supplier;
    }

    // Constructor 2: Essential parameters only
    public Product(String productId, String name, double price) {
        // menggunakan this() untuk constructor chaining
        this(productId, name, "No description", price, "Uncategorized", 0, "Unknown Supplier");
    }

    // Constructor 3: Copy constructor
    public Product(Product other) {
        this(other.productId + "_COPY", other.name, other.description, other.price,
                other.category, other.inStock, other.supplier);
    }

    // Constructor 4: Default constructor (nilai default)
    public Product() {
        this("DEFAULT", "Produk Default", "Belum diisi", 0.0, "Belum dikategorikan", 0, "Tidak diketahui");
    }

    // Instance methods
    public void displayProductInfo() {
        System.out.println("[" + productId + "] " + name + " - " + category);
        System.out.println("Deskripsi: " + description);
        System.out.println("Harga: Rp" + price + " | Stok: " + inStock + " | Supplier: " + supplier);
        System.out.println("---------------------------------------");
    }

    public void updateStock(int quantity) {
        this.inStock += quantity;
        System.out.println("Stok " + this.name + " diperbarui: +" + quantity + " (Total: " + inStock + ")");
    }

    public void applyDiscount(double percentage) {
        double discount = this.price * (percentage / 100);
        this.price -= discount;
        System.out.println("Diskon " + percentage + "% diterapkan ke " + this.name + " → Harga baru: Rp" + price);
    }

    public boolean isAvailable() {
        return this.inStock > 0;
    }
}

// ===== CLASS 3: EMPLOYEE =====
class Employee {
    String employeeId;
    String firstName;
    String lastName;
    String department;
    String position;
    double salary;
    LocalDate hireDate;

    // Constructor 1: minimal (hanya ID dan nama)
    public Employee(String employeeId, String firstName, String lastName) {
        this(employeeId, firstName, lastName, "Unknown", "Staff", 5000000, LocalDate.now());
    }

    // Constructor 2: lebih lengkap
    public Employee(String employeeId, String firstName, String lastName,
                    String department, String position, double salary, LocalDate hireDate) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }

    public int calculateYearsOfService() {
        return Period.between(this.hireDate, LocalDate.now()).getYears();
    }

    public void getEmployeeInfo() {
        System.out.println("[" + employeeId + "] " + getFullName() +
                " | Dept: " + department + " | Posisi: " + position +
                " | Gaji: Rp" + salary +
                " | Lama kerja: " + calculateYearsOfService() + " tahun");
    }

    public void giveRaise(double percentage) {
        double raise = this.salary * (percentage / 100);
        this.salary += raise;
        System.out.println(this.getFullName() + " mendapat kenaikan gaji " + percentage + "% → Gaji baru: Rp" + salary);
    }
}

// ===== CLASS 4: INITIALIZATION DEMO =====
class InitializationDemo {
    // Urutan inisialisasi object
    int a = initializeA();
    static int b = initializeStaticB();

    // Constructor
    public InitializationDemo() {
        System.out.println("→ Constructor InitializationDemo dijalankan");
    }

    private int initializeA() {
        System.out.println("Inisialisasi instance variable a");
        return 10;
    }

    private static int initializeStaticB() {
        System.out.println("Inisialisasi static variable b");
        return 20;
    }
}