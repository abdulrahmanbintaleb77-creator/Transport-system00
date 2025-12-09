public class Train extends Vehicle {
    private int numberOfWagons;

    public Train(int id, String vehicleNumber, int capacity, double ticketPrice, int numberOfWagons) {
        super(id, vehicleNumber, capacity, ticketPrice);
        this.numberOfWagons = numberOfWagons;
    }

    public void displayInfo() {
        System.out.println("Train - Numbers: " + getVehicleNumber());
        System.out.println("Capacity: " + getCapacity() + " Passengers");
        System.out.println("Ticket Price: " + getTicketPrice() + " SAR");
        System.out.println("Number of Wagons: " + numberOfWagons);
    }

    public void checkSchedule() {
        System.out.println("Train Schedule: Every 30 minutes");
    }
}
