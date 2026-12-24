import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    static Connection con;

    public static Connection getConnection() {
        try {
            // Register the driver (MUST for JDK 1.8)
            Class.forName("org.sqlite.JDBC");

            // Connect to SQLite DB file (auto-created if not exists)
            String url = "jdbc:sqlite:students.db";
            con = DriverManager.getConnection(url);

            System.out.println("✅ Connection successful!");
        } catch (Exception e) {
            System.out.println("❌ Connection Error: " + e.getMessage());
        }
        return con;
    }
}
