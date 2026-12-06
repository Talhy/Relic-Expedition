    import java.util.Scanner;

    public class Main {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            Expedition game = new Expedition();
            boolean running = true;

            System.out.println("=== RELIC EXPEDITION ===");
            System.out.println("Objective: Explore the map, collect all relics (R), and reach the exit (X) before running out of energy.");

            while (running) {
                System.out.println("\n--- MAIN MENU ---");
                System.out.println("1. New Game");
                System.out.println("2. Exit");
                System.out.print("Select an option: ");

                String choice = scanner.nextLine().trim();

                if (choice.equals("1")) {
                    startNewSession(scanner, game);
                } else if (choice.equals("2")) {
                    System.out.println("Exiting Relic Expedition. Goodbye!");
                    running = false;
                } else {
                    System.out.println("Invalid option. Please enter 1 or 2.");
                }
            }
        }

        private static void startNewSession(Scanner scanner, Expedition game) {
            int rows = readDimension(scanner, "Enter number of rows (5-12): ");
            int cols = readDimension(scanner, "Enter number of columns (5-12): ");

            boolean started = game.startNewGame(rows, cols);
            if (started) {
                System.out.println("\nNew game initialized!");
                System.out.println("Status: " + game.getStatus());
                System.out.println("Start Position: (" + game.getRow() + ", " + game.getColumn() + ")");
                System.out.println("Energy: " + game.getEnergy() + "/" + game.getMaxEnergy());
                System.out.println("Relics: " + game.getCollectedRelics() + "/" + game.getRequiredRelics());
                System.out.println("Moves: " + game.getMoves());
                System.out.println("[Stage 1 Note: Full map generation and movement gameplay will be available in Stage 2.]");
            } else {
                System.out.println("Failed to start game. Dimensions must be between 5 and 12.");
            }
        }

        private static int readDimension(Scanner scanner, String prompt) {
            while (true) {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                try {
                    int value = Integer.parseInt(input);
                    if (value >= 5 && value <= 12) {
                        return value;
                    }
                    System.out.println("Out of range. Please enter a number between 5 and 12.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number. Please enter an integer.");
                }
            }
        }
    }