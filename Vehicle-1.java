public abstract class Vehicle {
    private int id;
    private String vehicleNumber;
    private int capacity;
    private double ticketPrice;

    public Vehicle(int id, String vehicleNumber, int capacity, double ticketPrice) {
        this.id = id;
        this.vehicleNumber = vehicleNumber;
        this.capacity = capacity;
        this.ticketPrice = ticketPrice;
    }

    public int getId() { return id; }
    public String getVehicleNumber() { return vehicleNumber; }
    public int getCapacity() { return capacity; }
    public double getTicketPrice() { return ticketPrice; }

    public void setCapacity(int capacity) { 
        if (capacity > 0) this.capacity = capacity; 
    }
    
    public void setTicketPrice(double ticketPrice) { 
        if (ticketPrice > 0) this.ticketPrice = ticketPrice; 
    }

    public abstract void displayInfo();

    public void startTrip() {
        System.out.println("Trip started: " + vehicleNumber);
    }
}
