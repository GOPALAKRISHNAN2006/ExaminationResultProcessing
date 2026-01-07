import java.sql.*;

public class StudentDAO {

    public static void addStudent(String name, String email) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO student(name, email) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.executeUpdate();
            System.out.println("Student added successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewStudents() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM student";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("ID\tName\tEmail");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "\t" +
                    rs.getString("name") + "\t" +
                    rs.getString("email")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
