import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentDAO {

    // Add a student profile
    public boolean addStudent(Student student) {

        String sql = "INSERT INTO student_profiles (user_id, first_name, last_name, student_number, emergency_contact) VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, student.getUserId());
            stmt.setString(2, student.getFirstName());
            stmt.setString(3, student.getLastName());
            stmt.setString(4, student.getStudentNumber());
            stmt.setString(5, student.getEmergencyContact());

            stmt.executeUpdate();

            conn.close();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
