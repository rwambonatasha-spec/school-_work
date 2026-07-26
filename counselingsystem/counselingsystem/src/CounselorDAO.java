import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CounselorDAO {

    // Add a counselor profile
    public boolean addCounselor(Counselor counselor) {

        String sql = "INSERT INTO counselor_profiles (user_id, first_name, last_name, specialization) VALUES (?, ?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, counselor.getUserId());
            stmt.setString(2, counselor.getFirstName());
            stmt.setString(3, counselor.getLastName());
            stmt.setString(4, counselor.getSpecialization());

            stmt.executeUpdate();

            conn.close();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}