public class Driver {
    private int id;
    private String name;
    private String vehicleType;
    private String vehicleModel;
    private String vehicleNumber;
    private double rating;
    private int totalRatings;

    // Constructor
    public Driver(int id, String name, String vehicleType, String vehicleModel, String vehicleNumber) {
        this.id = id;
        this.name = name;
        this.vehicleType = vehicleType;
        this.vehicleModel = vehicleModel;
        this.vehicleNumber = vehicleNumber;
        this.rating = 0.0;
        this.totalRatings = 0;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getVehicleModel() {
        return vehicleModel;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public double getRating() {
        return rating;
    }

    // Add rating from user
    public void addRating(int stars) {
        totalRatings++;
        rating = ((rating * (totalRatings - 1)) + stars) / totalRatings;
    }

    // Fare calculation based on type and distance
    public double calculateFare(double distance) {
        double baseFare = 30;
        double ratePerKm = 12;

        switch (vehicleType.toLowerCase()) {
            case "bike":
                baseFare = 20;
                ratePerKm = 7;
                break;
            case "auto":
                baseFare = 30;
                ratePerKm = 10;
                break;
            case "car":
                if (vehicleModel.equalsIgnoreCase("mini")) {
                    baseFare = 40;
                    ratePerKm = 12;
                } else if (vehicleModel.equalsIgnoreCase("sedan")) {
                    baseFare = 50;
                    ratePerKm = 15;
                } else if (vehicleModel.equalsIgnoreCase("suv")) {
                    baseFare = 70;
                    ratePerKm = 20;
                }
                break;
            case "suv":
            case "luxury":
                baseFare = 100;
                ratePerKm = 25;
                break;
        }

        return baseFare + (distance * ratePerKm);
    }

    // Display driver info
    public void displayDriver() {
        System.out.println("Driver: " + name +
                " | Vehicle: " + vehicleType + " - " + vehicleModel +
                " (" + vehicleNumber + ") | Rating: " + String.format("%.1f", rating));
    }
}

