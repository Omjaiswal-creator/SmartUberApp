import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class APIHandler {

    /**
     * Fetch all rides from database
     */
    public static void showAllRides(Connection conn) {
        String sql = "SELECT id, user_phone, pickup, drop_location, fare FROM rides";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n📊 Ride History");
            System.out.println("----------------------------------");

            boolean hasData = false;

            while (rs.next()) {
                hasData = true;
                System.out.println(
                        "Ride ID: " + rs.getInt("id") +
                        " | Phone: " + rs.getString("user_phone") +
                        " | From: " + rs.getString("pickup") +
                        " | To: " + rs.getString("drop_location") +
                        " | Fare: ₹" + rs.getDouble("fare")
                );
            }

            if (!hasData) {
                System.out.println("No rides found.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Failed to fetch rides");
            e.printStackTrace();
        }
    }

    /**
     * Save a new ride
     */
    public static void saveRide(Connection conn, String phone,
                                String pickup, String drop, double fare) {

        String sql =
                "INSERT INTO rides (user_phone, pickup, drop_location, fare) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, phone);
            ps.setString(2, pickup);
            ps.setString(3, drop);
            ps.setDouble(4, fare);

            ps.executeUpdate();
            System.out.println("✅ Ride saved successfully");

        } catch (SQLException e) {
            System.out.println("❌ Failed to save ride");
            e.printStackTrace();
        }
    }
}
