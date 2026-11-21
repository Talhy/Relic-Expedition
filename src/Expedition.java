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
        this.map = new char[0][0];
        this.row = -1;
        this.column = -1;
        this.energy = 0;
        this.maxEnergy = 0;
        this.collectedRelics = 0;
        this.requiredRelics = 0;
        this.moves = 0;
        this.status = "NOT_STARTED";
    }

    // stage 2 de doldurulcak fonkisyonlar
    public boolean startNewGame(int rows, int cols) {
        if (rows < 5 || rows > 12 || cols < 5 || cols > 12) {
            return false;
        }
        // Stage 1 icin baslangıc
        this.map = new char[rows][cols];
        this.row = 0;
        this.column = 0;
        this.maxEnergy = 4 * rows * cols;
        this.energy = this.maxEnergy;
        this.collectedRelics = 0;
        this.requiredRelics = 3;
        this.moves = 0;
        this.status = "ACTIVE";
        return true;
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
        if (direction == null || (!direction.equals("U") && !direction.equals("D")
                && !direction.equals("L") && !direction.equals("R"))) {
            return "INVALID_COMMAND";
        }

        return "MOVED";
    }

    public String execute(String command) {

        if (command == null || command.trim().isEmpty()) {
            return "INVALID_COMMAND";
        }
        return "INVALID_COMMAND";
    }

    public String renderMap() {
        if ("NOT_STARTED".equals(status) || map.length == 0) {
            return "";
        }
        return "";
    }


}