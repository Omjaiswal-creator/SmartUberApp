public class User {
    private int id;
    private String name;
    private String phone;
    private String type; // RIDER or DRIVER
    private String vehicleType;
    private String vehicleModel;
    private String vehicleNumber;
    private float rating;
    private int totalRatings;

    public User(int id, String name, String phone, String type) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.type = type;
    }

    public User(int id, String name, String phone, String type,
                String vehicleType, String vehicleModel, String vehicleNumber,
                float rating, int totalRatings) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.type = type;
        this.vehicleType = vehicleType;
        this.vehicleModel = vehicleModel;
        this.vehicleNumber = vehicleNumber;
        this.rating = rating;
        this.totalRatings = totalRatings;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getType() { return type; }
    public String getVehicleType() { return vehicleType; }
    public String getVehicleModel() { return vehicleModel; }
    public String getVehicleNumber() { return vehicleNumber; }
    public float getRating() { return rating; }
    public int getTotalRatings() { return totalRatings; }

    public void addRating(int stars) {
        rating = ((rating * totalRatings) + stars) / (totalRatings + 1);
        totalRatings++;
    }
}
