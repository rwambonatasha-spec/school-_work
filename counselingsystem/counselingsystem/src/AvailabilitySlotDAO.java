import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AvailabilitySlotDAO {

    // Add a new availability slot
    public boolean addAvailabilitySlot(AvailabilitySlot slot) {

        String sql = "INSERT INTO availability_slots (counselor_id, start_time, end_time, is_booked) VALUES (?, ?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, slot.getCounselorId());
            stmt.setTimestamp(2, slot.getStartTime());
            stmt.setTimestamp(3, slot.getEndTime());
            stmt.setBoolean(4, slot.isBooked());

            stmt.executeUpdate();

            conn.close();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
