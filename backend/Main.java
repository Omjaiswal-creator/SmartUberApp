import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("? Welcome to UberX Premium India");

        // 1️⃣ Connect to DB
        Connection conn = Database.getConnection();
        if (conn == null) {
            System.out.println("❌ Cannot proceed without DB connection");
            return;
        }

        Scanner sc = new Scanner(System.in);

        try {
            // 2️⃣ OTP Login
            System.out.print("Enter your phone for OTP login: ");
            String phone = sc.nextLine().trim();

            // Generate OTP
            Random rand = new Random();
            int otp = 100000 + rand.nextInt(900000);
            System.out.println("OTP sent: " + otp);

            System.out.print("Enter OTP: ");
            int enteredOtp = sc.nextInt();
            sc.nextLine(); // consume newline

            if (enteredOtp != otp) {
                System.out.println("❌ Invalid OTP. Exiting.");
                return;
            }

            // 3️⃣ Get Rider Name
            System.out.print("Enter your name: ");
            String name = sc.nextLine().trim();

            // 4️⃣ Check if user exists
            String checkUserSQL = "SELECT id FROM users WHERE phone=?";
            PreparedStatement psCheck = conn.prepareStatement(checkUserSQL);
            psCheck.setString(1, phone);
            ResultSet rs = psCheck.executeQuery();

            int riderId;
            if (rs.next()) {
                riderId = rs.getInt("id");
                System.out.println("✅ Welcome back, " + name + "!");
            } else {
                // Insert new user
                String insertUserSQL = "INSERT INTO users (phone, name) VALUES (?, ?)";
                PreparedStatement psInsert = conn.prepareStatement(insertUserSQL, PreparedStatement.RETURN_GENERATED_KEYS);
                psInsert.setString(1, phone);
                psInsert.setString(2, name);
                psInsert.executeUpdate();

                ResultSet generatedKeys = psInsert.getGeneratedKeys();
                if (generatedKeys.next()) {
                    riderId = generatedKeys.getInt(1);
                } else {
                    System.out.println("❌ Failed to register user");
                    return;
                }
                System.out.println("✅ User registered successfully");
            }

            // 5️⃣ Ride Booking
            System.out.print("Enter Pickup Location: ");
            String pickup = sc.nextLine().trim();

            System.out.print("Enter Drop Location: ");
            String drop = sc.nextLine().trim();

            System.out.print("Enter Distance in km: ");
            double distance = sc.nextDouble();
            sc.nextLine(); // consume newline

            // 6️⃣ Assign a driver dynamically
            String driverSQL = "SELECT id, name, vehicle_type, vehicle_model FROM drivers ORDER BY RAND() LIMIT 1";
            PreparedStatement psDriver = conn.prepareStatement(driverSQL);
            ResultSet rsDriver = psDriver.executeQuery();

            int driverId = 0;
            String driverName = "";
            String vehicleType = "";
            String vehicleModel = "";

            if (rsDriver.next()) {
                driverId = rsDriver.getInt("id");
                driverName = rsDriver.getString("name");
                vehicleType = rsDriver.getString("vehicle_type");
                vehicleModel = rsDriver.getString("vehicle_model");
                System.out.println("Assigned driver: " + driverName + " | " + vehicleType + " - " + vehicleModel);
            } else {
                System.out.println("❌ No drivers available at the moment.");
                return;
            }

            // 7️⃣ Calculate fare
            double fare = calculateFare(vehicleType, vehicleModel, distance);

            // 8️⃣ Insert ride
            String insertRideSQL = "INSERT INTO rides (rider_id, driver_id, pickup, drop_location, distance, fare) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement psRide = conn.prepareStatement(insertRideSQL);
            psRide.setInt(1, riderId);
            psRide.setInt(2, driverId);
            psRide.setString(3, pickup);
            psRide.setString(4, drop);
            psRide.setDouble(5, distance);
            psRide.setDouble(6, fare);
            psRide.executeUpdate();

            System.out.println("🚘 Ride booked successfully!");
            System.out.println("Pickup: " + pickup + " | Drop: " + drop);
            System.out.println("Distance: " + distance + " km | Fare: ₹" + String.format("%.2f", fare));

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Database.close(conn);
            sc.close();
        }
    }

    // Fare calculation based on vehicle type and model
    private static double calculateFare(String vehicleType, String vehicleModel, double distance) {
        double baseFare = 30;
        double ratePerKm = 12;

        if (vehicleType.equalsIgnoreCase("Bike")) {
            if (vehicleModel.equalsIgnoreCase("Premium")) {
                baseFare = 25; ratePerKm = 10;
            } else {
                baseFare = 20; ratePerKm = 7;
            }
        } else if (vehicleType.equalsIgnoreCase("Auto")) {
            baseFare = 30; ratePerKm = 10;
        } else if (vehicleType.equalsIgnoreCase("Car")) {
            switch (vehicleModel.toLowerCase()) {
                case "mini": baseFare = 40; ratePerKm = 12; break;
                case "sedan": baseFare = 50; ratePerKm = 15; break;
                case "suv": baseFare = 70; ratePerKm = 20; break;
                default: baseFare = 40; ratePerKm = 12;
            }
        }

        return baseFare + (distance * ratePerKm);
    }
}
