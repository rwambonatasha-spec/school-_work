import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SessionNoteDAO {

    // Add a session note
    public boolean addSessionNote(SessionNote note) {

        String sql = "INSERT INTO session_notes (appointment_id, encrypted_content) VALUES (?, ?)";

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, note.getAppointmentId());
            stmt.setString(2, note.getEncryptedContent());

            stmt.executeUpdate();

            conn.close();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
