import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserDAO {

    public void registerUser(User user) {

        String sql = "INSERT INTO users(email, password_hash, role) VALUES (?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, user.getEmail());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getRole());

            stmt.executeUpdate();

            System.out.println("User registered successfully!");

            conn.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
} 
    

