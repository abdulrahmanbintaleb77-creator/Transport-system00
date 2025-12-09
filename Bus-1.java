public class Bus extends Vehicle {
    private int numberOfFloors;

    public Bus(int id, String vehicleNumber, int capacity, double ticketPrice, int numberOfFloors) {
        super(id, vehicleNumber, capacity, ticketPrice);
        this.numberOfFloors = numberOfFloors;
    }

    @Override
    public void displayInfo() {
        System.out.println(" Bus - Number: " + getVehicleNumber());
        System.out.println("Cabacity: " + getCapacity() + " Passengers");
        System.out.println("Ticket Price: " + getTicketPrice() + " SAR");
        System.out.println("Number of Floors: " + numberOfFloors);
    }

    public void announceStop(String stopName) {
        System.out.println("Next Stop: " + stopName);
    }
}
