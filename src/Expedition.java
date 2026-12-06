
import java.util.Random;

public class Expedition {

    private char[][] map;
    private int row;
    private int column;
    private int energy;
    private int maxEnergy;
    private int collectedRelics;
    private int requiredRelics;
    private int moves;
    private String status;

    public Expedition() {
        map = new char[0][0];
        row = -1;
        column = -1;
        energy = 0;
        maxEnergy = 0;
        collectedRelics = 0;
        requiredRelics = 0;
        moves = 0;
        status = "NOT_STARTED";
    }

    public boolean startNewGame(int rows, int cols) {

        if (rows < 5 || rows > 12 || cols < 5 || cols > 12) {
            return false;
        }

        map = new char[rows][cols];

        // Fill the map with empty spaces
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                map[i][j] = '.';
            }
        }

        // Starting position
        row = 0;
        column = 0;
        map[0][0] = 'S';

        // Place the exit
        placeRandomTile('X');

        // Place relics
        for (int i = 0; i < 3; i++) {
            placeRandomTile('R');
        }

        // Place hazards
        for (int i = 0; i < 3; i++) {
            placeRandomTile('H');
        }

        // Place the energy cache
        placeRandomTile('C');

        maxEnergy = 4 * rows * cols;
        energy = maxEnergy;

        collectedRelics = 0;
        requiredRelics = 3;
        moves = 0;
        status = "ACTIVE";

        return true;
    }

    private void placeRandomTile(char tile) {

        Random random = new Random(System.nanoTime());

        int randomRow;
        int randomColumn;

        do {
            randomRow = random.nextInt(map.length);
            randomColumn = random.nextInt(map[0].length);

        } while (map[randomRow][randomColumn] != '.');

        map[randomRow][randomColumn] = tile;
    }

    public char[][] getMap() {

        char[][] copy = new char[map.length][];

        for (int i = 0; i < map.length; i++) {
            copy[i] = new char[map[i].length];

            for (int j = 0; j < map[i].length; j++) {
                copy[i][j] = map[i][j];
            }
        }

        return copy;
    }

    public String move(String direction) {

        if (!"ACTIVE".equals(status)) {
            return "NOT_ACTIVE";
        }

        if (direction == null ||
                (!direction.equals("U") &&
                        !direction.equals("D") &&
                        !direction.equals("L") &&
                        !direction.equals("R"))) {
            return "INVALID_COMMAND";
        }

        int newRow = row;
        int newColumn = column;

        if (direction.equals("U")) {
            newRow--;
        } else if (direction.equals("D")) {
            newRow++;
        } else if (direction.equals("L")) {
            newColumn--;
        } else if (direction.equals("R")) {
            newColumn++;
        }

        // Check map boundaries
        if (newRow < 0 || newRow >= map.length ||
                newColumn < 0 || newColumn >= map[0].length) {
            return "BLOCKED";
        }

        // Move the player
        row = newRow;
        column = newColumn;
        moves++;

        // Every valid move costs 1 energy
        energy--;

        // Check energy before applying tile effects
        if (energy <= 0) {
            energy = 0;
            status = "DEFEAT";
            return "DEFEAT";
        }

        char currentTile = map[row][column];

        if (currentTile == 'R') {
            collectedRelics++;
            map[row][column] = '.';

        } else if (currentTile == 'H') {
            energy -= 2;

            if (energy <= 0) {
                energy = 0;
                status = "DEFEAT";
                return "DEFEAT";
            }

        } else if (currentTile == 'C') {
            energy += 5;

            if (energy > maxEnergy) {
                energy = maxEnergy;
            }

            map[row][column] = '.';

        } else if (currentTile == 'X') {

            if (collectedRelics == requiredRelics) {
                status = "VICTORY";
                return "VICTORY";
            } else {
                status = "ABANDONED";
                return "ABANDONED";
            }
        }

        return "MOVED";
    }

    public String execute(String command) {

        if (command == null || command.trim().isEmpty()) {
            return "INVALID_COMMAND";
        }

        String input = command.trim().toLowerCase();

        if (input.equals("u")) {
            return move("U");

        } else if (input.equals("d")) {
            return move("D");

        } else if (input.equals("l")) {
            return move("L");

        } else if (input.equals("r")) {
            return move("R");

        } else if (input.equals("status")) {
            return "Status: " + status +
                    ", Energy: " + energy +
                    ", Relics: " + collectedRelics +
                    "/" + requiredRelics +
                    ", Moves: " + moves;

        } else if (input.equals("map")) {
            return renderMap();

        } else if (input.equals("help")) {
            return "U D L R status map help quit";

        } else if (input.equals("quit")) {

            if ("ACTIVE".equals(status)) {
                status = "ABANDONED";
            }

            return "ABANDONED";
        }

        return "INVALID_COMMAND";
    }

    public String renderMap() {

        if ("NOT_STARTED".equals(status) || map.length == 0) {
            return "";
        }

        String result = "";

        for (int i = 0; i < map.length; i++) {

            for (int j = 0; j < map[i].length; j++) {

                if (i == row && j == column) {
                    result += "@";
                } else {
                    result += map[i][j];
                }

                if (j < map[i].length - 1) {
                    result += " ";
                }
            }

            if (i < map.length - 1) {
                result += "\n";
            }
        }

        return result;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public int getEnergy() {
        return energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public int getCollectedRelics() {
        return collectedRelics;
    }

    public int getRequiredRelics() {
        return requiredRelics;
    }

    public int getMoves() {
        return moves;
    }

    public String getStatus() {
        return status;
    }

    public int getScore() {

        if ("NOT_STARTED".equals(status)) {
            return 0;
        }

        return (100 * collectedRelics) + (5 * energy);
    }
}
