
package Q4_sql_injection;

import java.sql.*;

public class JdbcExample {
    public User findByEmail(Connection connection, String email) throws Exception {
        String sql = "SELECT id, name, email FROM users WHERE email = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getLong("id"), rs.getString("name"), rs.getString("email"));
                }
                return null;
            }
        }
    }

    public record User(long id, String name, String email) {}
}
