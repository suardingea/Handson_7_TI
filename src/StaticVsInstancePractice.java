public class StaticVsInstancePractice {
    public static void main(String[] args) {
        // ===== STATIC VARIABLES DEMO =====
        System.out.println("=== STATIC VARIABLES DEMO ===");
        Counter c1 = new Counter("Counter 1");
        Counter c2 = new Counter("Counter 2");
        Counter c3 = new Counter("Counter 3");

        c1.displayCounterInfo();
        c2.displayCounterInfo();
        c3.displayCounterInfo();
        System.out.println("Global count (shared): " + Counter.getGlobalCount());

        // ===== STATIC METHODS DEMO =====
        System.out.println("\n=== STATIC METHODS DEMO ===");
        System.out.println("Circle area radius 5: " + MathUtils.calculateCircleArea(5));
        System.out.println("Distance between (0,0) and (3,4): " + MathUtils.calculateDistance(0,0,3,4));
        System.out.println("Factorial 5: " + MathUtils.factorial(5));
        System.out.println("Is 17 prime? " + MathUtils.isPrime(17));

        // ===== STATIC VS INSTANCE COMPARISON =====
        System.out.println("\n=== STATIC VS INSTANCE COMPARISON ===");
        System.out.println("c1 instanceCount: " + c1.getInstanceCount());
        System.out.println("c2 instanceCount: " + c2.getInstanceCount());
        System.out.println("c3 instanceCount: " + c3.getInstanceCount());
        System.out.println("GlobalCount shared across all objects: " + Counter.getGlobalCount());

        // ===== STATIC INITIALIZATION =====
        System.out.println("\n=== STATIC INITIALIZATION ===");
        System.out.println("App Name from Counter: " + Counter.APP_NAME);
        DatabaseConnection db1 = DatabaseConnection.getConnection();
        DatabaseConnection db2 = DatabaseConnection.getConnection();
        System.out.println("Active connections: " + DatabaseConnection.getActiveConnectionCount());

        // ===== BEST PRACTICES =====
        System.out.println("\n=== BEST PRACTICES ===");
        Student.setUniversityName("Universitas Contoh");
        Student s1 = new Student("S001", "Ardin", "Teknik Informatika", 3.8);
        Student s2 = new Student("S002", "Ana", "Akuntansi", 3.2);

        s1.displayStudentInfo();
        s2.displayStudentInfo();
        System.out.println("Total students: " + Student.getTotalStudents());
        System.out.println("University: " + Student.getUniversityName());
    }
}

// ================= CLASS DEFINITIONS =================

class Counter {
    // Static variables
    static int globalCount = 0;
    static final String APP_NAME;

    // Instance variables
    int instanceCount = 0;
    String counterName;

    // Static initialization block
    static {
        APP_NAME = "CounterApp";
        System.out.println("Static block initialized: " + APP_NAME);
    }

    // Constructor
    Counter(String name) {
        counterName = name;
        globalCount++;
        instanceCount++;
    }

    // Static methods
    static int getGlobalCount() { return globalCount; }
    static void resetGlobalCount() { globalCount = 0; }
    static void displayAppInfo() { System.out.println(APP_NAME); }

    // Instance methods
    int getInstanceCount() { return instanceCount; }
    void incrementInstance() { instanceCount++; }
    void displayCounterInfo() {
        System.out.println(counterName + " - InstanceCount: " + instanceCount + ", GlobalCount: " + globalCount);
    }
}

class MathUtils {
    // Constants
    static final double PI = 3.1415926535;
    static final double E = 2.718281828;

    // Static utility methods
    static double calculateCircleArea(double radius) { return PI * radius * radius; }
    static double calculateDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2-x1,2) + Math.pow(y2-y1,2));
    }
    static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i=2;i<=Math.sqrt(number);i++) {
            if (number % i == 0) return false;
        }
        return true;
    }
    static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n-1);
    }
    static double power(double base, int exponent) {
        return Math.pow(base, exponent);
    }

    private MathUtils() {} // private constructor untuk utility class
}

class DatabaseConnection {
    // Static variables untuk connection pool
    static int maxConnections = 5;
    static int activeConnections = 0;
    static boolean isInitialized = false;

    // Instance variables
    String connectionId;
    boolean isConnected = false;
    String database = "DemoDB";

    // Static initialization
    static {
        System.out.println("Initializing connection pool...");
        isInitialized = true;
    }

    // Static methods untuk connection management
    static DatabaseConnection getConnection() {
        if (activeConnections >= maxConnections) {
            System.out.println("Max connections reached!");
            return null;
        }
        activeConnections++;
        return new DatabaseConnection("Conn-" + activeConnections);
    }

    static void closeAllConnections() {
        activeConnections = 0;
        System.out.println("All connections closed!");
    }

    static int getActiveConnectionCount() { return activeConnections; }

    // Constructor
    private DatabaseConnection(String id) { this.connectionId = id; isConnected = true; }

    // Instance methods
    void connect() { isConnected = true; }
    void disconnect() { isConnected = false; }
    void executeQuery(String query) { System.out.println(connectionId + " executing: " + query); }
}

class Student {
    // Static variables
    static String universityName;
    static int totalStudents = 0;

    // Instance variables
    String studentId, name, major;
    double gpa;

    // Constructor
    Student(String studentId, String name, String major, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
        totalStudents++;
    }

    // Static methods
    static int getTotalStudents() { return totalStudents; }
    static void setUniversityName(String name) { universityName = name; }
    static String getUniversityName() { return universityName; }

    // Instance methods
    void updateGPA(double newGPA) { this.gpa = newGPA; }
    void displayStudentInfo() {
        System.out.println(name + " (" + studentId + ") - Major: " + major + ", GPA: " + gpa);
    }
    boolean isHonorStudent() { return gpa >= 3.5; }
}
