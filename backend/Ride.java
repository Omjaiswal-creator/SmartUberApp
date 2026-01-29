public class Ride {
    private int id;
    private User rider;
    private User driver;
    private String pickup;
    private String dropLocation;
    private double distance;
    private double fare;
    private String status;

    public Ride(int id, User rider, User driver, String pickup, String dropLocation, double distance, double fare, String status) {
        this.id = id;
        this.rider = rider;
        this.driver = driver;
        this.pickup = pickup;
        this.dropLocation = dropLocation;
        this.distance = distance;
        this.fare = fare;
        this.status = status;
    }

    public static double calculateFare(String vehicleType, double distance) {
        double base = 30, perKm = 12;
        switch(vehicleType.toLowerCase()){
            case "bike_normal": base=20; perKm=7; break;
            case "bike_premium": base=25; perKm=10; break;
            case "auto_standard": base=30; perKm=10; break;
            case "car_mini": base=40; perKm=12; break;
            case "car_sedan": base=55; perKm=15; break;
            case "car_suv": base=70; perKm=20; break;
            case "car_luxury": base=120; perKm=35; break;
        }
        return base + (distance*perKm);
    }

    public void showRideDetails() {
        System.out.println("\nRide Details:");
        System.out.println("Rider: " + rider.getName() + " | Phone: " + rider.getPhone());
        System.out.println("Driver: " + (driver!=null?driver.getName():"Pending") +
                           " | Vehicle: " + (driver!=null?driver.getVehicleType():"-"));
        System.out.println("Pickup: " + pickup + " | Drop: " + dropLocation);
        System.out.println("Distance: " + distance + " km | Fare: ₹" + String.format("%.2f", fare));
        System.out.println("Status: " + status);
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
