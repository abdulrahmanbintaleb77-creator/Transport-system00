import java.util.ArrayList;
import java.util.Scanner;

public class main {
    private static ArrayList<Vehicle> vehicles = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;

    public static void main(String[] args) {
        showMainMenu();
    }

    public static void showMainMenu() {
        while (true) {
            System.out.println("\n=== Transportation Management System ===");
            System.out.println("1. Add New Vehicle");
            System.out.println("2. Display All Vehicles");
            System.out.println("3. Search Vehicle");
            System.out.println("4. Update Vehicle ");
            System.out.println("5. Delete Vehicle");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addVehicle();
                    break;
                case 2:
                    displayAllVehicles();
                    break;
                case 3:
                    searchVehicle();
                    break;
                case 4:
                    updateVehicle();
                    break;
                case 5:
                    deleteVehicle();
                    break;
                case 6:
                    System.out.println("Thank you for using the system!");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    public static void addVehicle() {
        System.out.println("\n--- Add New Vehicle---");
        System.out.println("1. Taxi");
        System.out.println("2. Bus");
        System.out.println("3. Train");
        System.out.println(" Choose vehicle type : ");
        
        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter vehicle number: ");
        String number = scanner.nextLine();

        System.out.print("Enter passenger ncapacity: ");
        int capacity = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter ticket price: ");
        double ticketPrice = scanner.nextDouble();
        scanner.nextLine();

        Vehicle vehicle;
        switch (type) {
            case 1:
                System.out.print("Enter number of doors: ");
                int doors = scanner.nextInt();
                scanner.nextLine();
                vehicle = new Taxi(nextId++, number, capacity, ticketPrice, doors);
                break;
            case 2:
                System.out.print("Enter number of floors: ");
                int floors = scanner.nextInt();
                scanner.nextLine();
                vehicle = new Bus(nextId++, number, capacity, ticketPrice, floors);
                break;
            case 3:
                System.out.print("اEnter number of wagons: ");
                int wagons = scanner.nextInt();
                scanner.nextLine();
                vehicle = new Train(nextId++, number, capacity, ticketPrice, wagons);
                break;
            default:
                System.out.println("Invalid type!");
                return;
        }

        vehicles.add(vehicle);
        System.out.println("Vehicle added successfully!");
    }

    public static void displayAllVehicles() {
        System.out.println("\n--- All Vehicle ---");
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles registered.");
            return;
        }

        for (Vehicle vehicle : vehicles) {
            vehicle.displayInfo();
            System.out.println("-------------------");
        }
    }

    public static void searchVehicle() {
        System.out.println("\n--- Search Vehicle ---");
        System.out.print("Enter vehicle number to search: ");
        String searchNumber = scanner.nextLine();

        boolean found = false;
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVehicleNumber().equalsIgnoreCase(searchNumber)) {
                System.out.println("Vehicle found:");
                vehicle.displayInfo();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No vehicle found this number.");
        }
    }

    public static void updateVehicle() {
        System.out.println("\n--- Update Vehicle---");
        System.out.print("Enter vehicle number to update: ");
        String updateNumber = scanner.nextLine();

        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVehicleNumber().equalsIgnoreCase(updateNumber)) {
                System.out.print("Enter new capcaity: ");
                int newCapacity = scanner.nextInt();
                System.out.print("Enter new price: ");
                double newPrice = scanner.nextDouble();
                scanner.nextLine();

                vehicle.setCapacity(newCapacity);
                vehicle.setTicketPrice(newPrice);
                System.out.println("Data update!");
                return;
            }
        }
        System.out.println("No vehicle found with this number.");
    }

    public static void deleteVehicle() {
        System.out.println("\n--- Delete vehicle ---");
        System.out.print("Enter vehicle number to delete: ");
        String deleteNumber = scanner.nextLine();

        for (int i = 0; i < vehicles.size(); i++) {
            if (vehicles.get(i).getVehicleNumber().equalsIgnoreCase(deleteNumber)) {
                vehicles.remove(i);
                System.out.println("Vehicle deleted successfully");
                return;
            }
        }
        System.out.println("No vehicle found  with this number.");
    }
}
