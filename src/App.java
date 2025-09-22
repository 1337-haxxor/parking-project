import java.math.BigDecimal;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Campus Parking Permit Program");
            System.out.println("===============================\n");

            Permit permit = promptPermit(scanner);
            VehicleType vehicle = promptVehicle(scanner);
            boolean carpool = promptCarpool(scanner);
            int months = promptMonths(scanner);

            PermitCalculator calculator = new PermitCalculator();
            PermitBreakdown result = calculator.calculate(permit, vehicle, carpool, months);

            printReceipt(result);
        } finally {
            scanner.close();
        }
    }

    private static Permit promptPermit(Scanner scanner) {
        while (true) {
            System.out.println("Select Permit Type:");
            System.out.println("  1) Resident Permit – $45.00/month");
            System.out.println("  2) Commuter Permit – $35.00/month (auto 15% discount)");
            System.out.print("Enter 1 or 2: ");
            String line = scanner.nextLine().trim();
            switch (line) {
                case "1":
                    return new ResidentPermit();
                case "2":
                    return new CommuterPermit();
                default:
                    System.out.println("Invalid selection. Please try again.\n");
            }
        }
    }

    private static VehicleType promptVehicle(Scanner scanner) {
        while (true) {
            System.out.println("Select Vehicle Type:");
            System.out.println("  1) Car (no change)");
            System.out.println("  2) SUV (+15%)");
            System.out.println("  3) Motorcycle (-30%)");
            System.out.print("Enter 1, 2, or 3: ");
            String line = scanner.nextLine().trim();
            switch (line) {
                case "1":
                    return VehicleType.CAR;
                case "2":
                    return VehicleType.SUV;
                case "3":
                    return VehicleType.MOTORCYCLE;
                default:
                    System.out.println("Invalid selection. Please try again.\n");
            }
        }
    }

    private static boolean promptCarpool(Scanner scanner) {
        while (true) {
            System.out.print("Participate in carpool? (y/n): ");
            String line = scanner.nextLine().trim().toLowerCase();
            if (line.equals("y") || line.equals("yes"))
                return true;
            if (line.equals("n") || line.equals("no"))
                return false;
            System.out.println("Please enter 'y' or 'n'.\n");
        }
    }

    private static int promptMonths(Scanner scanner) {
        while (true) {
            System.out.print("How many months (1-12): ");
            String line = scanner.nextLine().trim();
            try {
                int m = Integer.parseInt(line);
                if (m >= 1 && m <= 12)
                    return m;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Please enter an integer between 1 and 12.\n");
        }
    }

    private static void printReceipt(PermitBreakdown permit) {
        System.out.println();
        System.out.println("===== Receipt =====");
        System.out.printf("Permit:            %s%n", permit.permitName);
        System.out.printf("Vehicle:           %s%n", formatVehicle(permit.vehicleType));
        System.out.printf("Carpool:           %s%n", permit.carpool ? "Yes" : "No");
        System.out.printf("Months:            %d%n", permit.months);
        System.out.printf("Monthly rate:      $%s%n", format(permit.monthlyRate));
        System.out.printf("Subtotal:          $%s%n", format(permit.subtotal));
        System.out.printf("Campus fee (5%%):   $%s%n", format(permit.campusFee));
        System.out.println("-------------------------");
        System.out.printf("Total:             $%s%n", format(permit.total));
    }

    private static String formatVehicle(VehicleType vehicle) {
        switch (vehicle) {
            case CAR:
                return "Car";
            case SUV:
                return "SUV";
            case MOTORCYCLE:
                return "Motorcycle";
            default:
                return vehicle.name();
        }
    }

    private static String format(BigDecimal bd) {
        return bd.setScale(2).toPlainString();
    }
}
