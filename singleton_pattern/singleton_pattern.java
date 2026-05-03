public class DatabaseConnection {
    private static DatabaseConnection instance;

    private DatabaseConnection() {
        // Simulasi koneksi DB
        System.out.println("Database connected...");
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public void query(String sql) {
        System.out.println("Executing query: " + sql);
    }
}

public class Main {
    public static void main(String[] args) {
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();

        db1.query("SELECT * FROM rooms");

        System.out.println(db1 == db2); // true (same instance)
    }
}
