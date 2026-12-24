import java.sql.*;

public class StudentDAO {

    public static void initializeDatabase() {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("❌ Init Error: Connection is null");
                return;
            }
            Statement st = con.createStatement();
            String sql = "CREATE TABLE IF NOT EXISTS students (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                         "name TEXT NOT NULL," +
                         "age INTEGER," +
                         "grade TEXT)";
            st.execute(sql);
            System.out.println("✅ Database Initialized");
        } catch (Exception e) {
            System.out.println("❌ Init Error: " + e.getMessage());
        }
    }

    public static void addStudent(Student s) throws Exception {
        Connection con = DBConnection.getConnection();
        if (con == null) {
            System.out.println("❌ Add Error: Connection is null");
            return;
        }

        String query = "INSERT INTO students(name, age, grade) VALUES (?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, s.name);
        pst.setInt(2, s.age);
        pst.setString(3, s.grade);
        pst.executeUpdate();
        System.out.println("✅ Student Added!");
    }

    public static void viewStudents() throws Exception {
        Connection con = DBConnection.getConnection();
        if (con == null) {
            System.out.println("❌ View Error: Connection is null");
            return;
        }

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id") +
                               ", Name: " + rs.getString("name") +
                               ", Age: " + rs.getInt("age") +
                               ", Grade: " + rs.getString("grade"));
        }
    }

    public static void updateStudent(Student s) throws Exception {
        Connection con = DBConnection.getConnection();
        if (con == null) {
            System.out.println("❌ Update Error: Connection is null");
            return;
        }

        String query = "UPDATE students SET name=?, age=?, grade=? WHERE id=?";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, s.name);
        pst.setInt(2, s.age);
        pst.setString(3, s.grade);
        pst.setInt(4, s.id);
        pst.executeUpdate();
        System.out.println("✅ Student Updated!");
    }

    public static void deleteStudent(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        if (con == null) {
            System.out.println("❌ Delete Error: Connection is null");
            return;
        }

        String query = "DELETE FROM students WHERE id=?";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1, id);
        pst.executeUpdate();
        System.out.println("✅ Student Deleted!");
    }
}
