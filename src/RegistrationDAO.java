import java.sql.*;

public class RegistrationDAO {

    public static void register(int studentId, int examId) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO registration(student_id, exam_id) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ps.setInt(2, examId);
            ps.executeUpdate();
            System.out.println("Student registered for exam");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewRegistrations() {
        try (Connection con = DBConnection.getConnection()) {
            String sql =
                "SELECT s.name, e.subject " +
                "FROM registration r " +
                "JOIN student s ON r.student_id = s.id " +
                "JOIN exam e ON r.exam_id = e.id";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("Student\tExam");
            while (rs.next()) {
                System.out.println(
                    rs.getString("name") + "\t" +
                    rs.getString("subject")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
