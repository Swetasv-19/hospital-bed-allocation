import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hospital hospital = new Hospital();
        AllocationEngine engine = new AllocationEngine(hospital);

        System.out.println("=== Hospital Bed Allocation Optimizer ===\n");

        setupWards(sc, hospital);

        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    admitPatientFlow(sc, engine);
                    break;
                case "2":
                    dischargePatientFlow(sc, engine);
                    break;
                case "3":
                    hospital.printAllWards();
                    break;
                case "4":
                    engine.printWaitlist();
                    break;
                case "5":
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.\n");
            }
        }

        sc.close();
    }

    private static void setupWards(Scanner sc, Hospital hospital) {
        System.out.print("How many wards do you want to configure? (e.g. 3): ");
        int wardCount = readInt(sc);

        for (int i = 1; i <= wardCount; i++) {
            System.out.println("\n--- Ward #" + i + " ---");
            System.out.print("Enter ward type/name (e.g. ICU, GENERAL, EMERGENCY): ");
            String type = sc.nextLine().trim();

            System.out.print("Enter number of beds in this ward: ");
            int capacity = readInt(sc);

            hospital.addWard(type, capacity);
            System.out.println("Added ward: " + type.toUpperCase() + " with " + capacity + " beds.");
        }
        System.out.println();
    }

    private static void printMenu() {
        System.out.println("---------------------------------------------");
        System.out.println("1. Admit new patient");
        System.out.println("2. Discharge patient");
        System.out.println("3. View bed status (all wards)");
        System.out.println("4. View waitlist");
        System.out.println("5. Exit");
        System.out.println("---------------------------------------------");
        System.out.print("Enter your choice: ");
    }

    private static void admitPatientFlow(Scanner sc, AllocationEngine engine) {
        System.out.print("Enter patient name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter severity (1 = CRITICAL, 2 = URGENT, 3 = STABLE): ");
        int severity = readIntInRange(sc, 1, 3);

        System.out.print("Enter required ward type (e.g. ICU, GENERAL, EMERGENCY): ");
        String wardType = sc.nextLine().trim();

        Patient patient = new Patient(name, severity, wardType);
        String result = engine.admitPatient(patient);
        System.out.println(result + "\n");
    }

    private static void dischargePatientFlow(Scanner sc, AllocationEngine engine) {
        System.out.print("Enter patient ID to discharge: ");
        int patientId = readInt(sc);

        String result = engine.dischargePatient(patientId);
        System.out.println(result + "\n");
    }

    private static int readInt(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, please try again: ");
            }
        }
    }
    private static int readIntInRange(Scanner sc, int min, int max) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.print("Please enter a number between " + min + " and " + max + ": ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, please try again: ");
            }
        }
    }
}