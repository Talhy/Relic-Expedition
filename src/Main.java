
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Expedition game = new Expedition();

        boolean running = true;

        System.out.println("=== RELIC EXPEDITION ===");
        System.out.println("Collect all relics (R) and reach the exit (X).");

        while (running) {

            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. New Game");
            System.out.println("2. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {

                startNewSession(scanner, game);

            } else if (choice.equals("2")) {

                System.out.println("Goodbye!");
                running = false;

            } else {

                System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }

    private static void startNewSession(Scanner scanner, Expedition game) {

        int rows = readDimension(scanner, "Enter rows (5-12): ");
        int cols = readDimension(scanner, "Enter columns (5-12): ");

        if (game.startNewGame(rows, cols)) {

            System.out.println("\nNew game started!");

            System.out.println("S = Start, X = Exit");
            System.out.println("R = Relic, H = Hazard");
            System.out.println("C = Supply Cache, @ = Player");

            playGame(scanner, game);
        }
    }

    private static void playGame(Scanner scanner, Expedition game) {

        while (game.getStatus().equals("ACTIVE")) {

            System.out.println("\n" + game.renderMap());

            System.out.println("\nEnergy: " + game.getEnergy() +
                    "/" + game.getMaxEnergy());

            System.out.println("Relics: " + game.getCollectedRelics() +
                    "/" + game.getRequiredRelics());

            System.out.println("Moves: " + game.getMoves());
            System.out.println("Score: " + game.getScore());

            System.out.println("\nCommands: U D L R status map help quit");
            System.out.print("Enter command: ");

            String command = scanner.nextLine();
            String result = game.execute(command);

            if (command.trim().equalsIgnoreCase("map")) {

                System.out.println(result);

            } else if (command.trim().equalsIgnoreCase("status")) {

                System.out.println("Status: " + result);
                System.out.println("Energy: " + game.getEnergy());
                System.out.println("Relics: " + game.getCollectedRelics());
                System.out.println("Moves: " + game.getMoves());

            } else if (command.trim().equalsIgnoreCase("help")) {

                System.out.println(result);

            } else if (result.equals("MOVED")) {

                System.out.println("You moved successfully.");

            } else if (result.equals("BLOCKED")) {

                System.out.println("You cannot move outside the map.");

            } else if (result.equals("INVALID_COMMAND")) {

                System.out.println("Invalid command.");

            } else if (result.equals("QUIT")) {

                System.out.println("You left the expedition.");

            } else if (result.equals("VICTORY")) {

                System.out.println("Congratulations! You won!");

            } else if (result.equals("DEFEAT")) {

                System.out.println("You ran out of energy!");

            } else if (result.equals("ABANDONED")) {

                System.out.println("You reached the exit without all relics.");

            } else if (result.equals("NOT_ACTIVE")) {

                System.out.println("The game is not active.");
            }
        }

        System.out.println("\n--- GAME OVER ---");
        System.out.println("Final Status: " + game.getStatus());
        System.out.println("Relics: " + game.getCollectedRelics() +
                "/" + game.getRequiredRelics());
        System.out.println("Energy: " + game.getEnergy());
        System.out.println("Moves: " + game.getMoves());
        System.out.println("Final Score: " + game.getScore());

        System.out.println("\nReturning to main menu...");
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

                System.out.println("Enter a number between 5 and 12.");

            } catch (NumberFormatException e) {

                System.out.println("Invalid number. Try again.");
            }
        }
    }
}
