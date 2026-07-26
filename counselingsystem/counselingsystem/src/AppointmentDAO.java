import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AppointmentDAO {

    // Book a new appointment
    public boolean bookAppointment(Appointment appointment) {

        String sql = "INSERT INTO appointments (student_id, counselor_id, slot_id, status) VALUES (?, ?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, appointment.getStudentId());
            stmt.setInt(2, appointment.getCounselorId());
            stmt.setInt(3, appointment.getSlotId());
            stmt.setString(4, appointment.getStatus());

            stmt.executeUpdate();

            conn.close();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
