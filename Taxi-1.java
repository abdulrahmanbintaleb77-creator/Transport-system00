public class Taxi extends Vehicle {
    private int numberOfDoors;

    public Taxi(int id, String vehicleNumber, int capacity, double ticketPrice, int numberOfDoors) {
        super(id, vehicleNumber, capacity, ticketPrice);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void displayInfo() {
        System.out.println("Taxi -Number: " + getVehicleNumber());
        System.out.println("Caoacity: " + getCapacity() + " راكب");
        System.out.println("Ticket price: " + getTicketPrice() + " ريال");
        System.out.println("Number of Doors: " + numberOfDoors);
    }

    public void calculateFare(double distance) {
        double fare = distance * getTicketPrice();
        System.out.println("Taxi Fare: " + fare + " SAR");
    }
}
