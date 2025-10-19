import java.util.Scanner;

// --- Main Program and Menu Logic ---
public class SpekeApartmentsManager {
    private static Scanner scanner = new Scanner(System.in);
    private static AccommodationArea activeArea = null;

    public static void main(String[] args) {
        GymArea gym = new GymArea();
        SwimmingArea pool = new SwimmingArea();

        activeArea = gym;
        System.out.println(" Speke Apartments Estates Manager Control Panel");
        System.out.println("Initial active area: *" + activeArea.getAreaName() + "*.");

        String command;
        do {
            displayMenu();
            command = readCommand();
            processCommand(command, gym, pool);
        } while (!command.equalsIgnoreCase("Q"));

        System.out.println(" Program exiting. Goodbye!");
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n--- Main Menu (Active: " + (activeArea != null ? activeArea.getAreaName() : "None") + ") ---");
        System.out.println("S - Select active area (G-Gym, P-Swimming)");
        System.out.println("W - Add *n* occupants");
        System.out.println("X - Remove *n* occupants (count >= 0)");
        System.out.println("Y - Switch ON light (1, 2, or 3)");
        System.out.println("Z - Switch OFF light (1, 2, or 3)");
        System.out.println("R - Report status");
        System.out.println("Q - Quit the program");
        System.out.print("Enter command: ");
    }

    private static String readCommand() {
        return scanner.nextLine().trim().toUpperCase();
    }

    private static void processCommand(String command, GymArea gym, SwimmingArea pool) {
        if (command.equalsIgnoreCase("Q")) {
            return;
        }

        if (activeArea == null && !command.equalsIgnoreCase("S")) {
            System.out.println(" Error: No active area selected. Please use 'S' first.");
            return;
        }

        switch (command) {
            case "S":
                handleAreaSelection(gym, pool);
                break;
            case "W":
                activeArea.addOccupants(promptForPositiveInteger("occupants to add"));
                break;
            case "X":
                activeArea.removeOccupants(promptForPositiveInteger("occupants to remove"));
                break;
            case "Y":
                activeArea.switchLightOn(promptForLightNumber("light to switch ON"));
                break;
            case "Z":
                activeArea.switchLightOff(promptForLightNumber("light to switch OFF"));
                break;
            case "R":
                activeArea.reportStatus();
                break;
            default:
                System.out.println(" Invalid command. Please try again.");
                break;
        }
    }

    private static int promptForPositiveInteger(String promptDetail) {
        while (true) {
            System.out.print("Enter number of " + promptDetail + " (n > 0): ");
            try {
                int n = Integer.parseInt(scanner.nextLine().trim());
                if (n > 0) {
                    return n;
                } else if (n == 0) {
                    System.out.println("Cannot use zero. Please enter a positive integer.");
                } else {
                    System.out.println("Cannot use negative numbers.");
                }
            } catch (NumberFormatException e) {
                System.out.println(" Error: Invalid input. Please enter a whole number.");
            }
        }
    }

    private static int promptForLightNumber(String promptDetail) {
        while (true) {
            System.out.print("Enter " + promptDetail + " (1, 2, or 3): ");
            try {
                int lightNum = Integer.parseInt(scanner.nextLine().trim());
                if (lightNum >= 1 && lightNum <= 3) {
                    return lightNum;
                } else {
                    System.out.println(" Error: Light number must be 1, 2, or 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input. Please enter a whole number (1, 2, or 3).");
            }
        }
    }

    private static void handleAreaSelection(GymArea gym, SwimmingArea pool) {
        System.out.print("Select area (G-Gym, P-Swimming): ");
        String selection = scanner.nextLine().trim().toUpperCase();
        switch (selection) {
            case "G":
                activeArea = gym;
                System.out.println(" Active area set to *Gym Area*.");
                break;
            case "P":
                activeArea = pool;
                System.out.println(" Active area set to *Swimming Pool Area*.");
                break;
            default:
                System.out.println(" Invalid selection. Please use 'G' or 'P'.");
                break;
        }
    }
}
