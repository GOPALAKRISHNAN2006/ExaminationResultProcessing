import java.sql.*;

public class ExamDAO {

    public static void addExam(String subject, String date) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO exam(subject, exam_date) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, subject);
            ps.setDate(2, Date.valueOf(date));
            ps.executeUpdate();
            System.out.println("Exam added successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewExams() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM exam";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("ID\tSubject\tDate");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "\t" +
                    rs.getString("subject") + "\t" +
                    rs.getDate("exam_date")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
