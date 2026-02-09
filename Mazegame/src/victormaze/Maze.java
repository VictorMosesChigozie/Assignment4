package victormaze;

public class Maze {
    // Attributes 
    private Tile[][] cells;
    private int size;

    // Constructor
    public Maze(int size) {
        this.size = size;
        this.cells = new Tile[size][size];
        buildstages();
    }

    private void buildstages() {
        // Loop through the cells to create tiles
        for (int a = 0; a < size; a++) {
            for (int b = 0; b < size; b++) {
                // Randomly decide if it's a wall 
                //  Random cells contain walls
                boolean Blocked = Math.random() < 0.35; 
                
                // (0,0) cannot be a wall or exit 
                if (a == 0 && b == 0) {
                    Blocked = false;
                }
                
                // Create the tile but initially no exit
                cells[a][b] = new Tile(Blocked, false);
            }
        }

        // Place the goal randomly 
        int goalA, goalB;
        do {
            goalA = (int) (Math.random() * size);
            goalB = (int) (Math.random() * size);
        } while ((goalA == 0 && goalB == 0) || cells[goalA][goalB].Blocked()); 
        // Keep looking if we picked (0,0) or a wall location

        
        cells[goalA][goalB] = new Tile(false, true);
    }

    // Processes 
    public Tile getTile(int a, int b) {
        // Safety check to prevent crashing if checking out of boundaries
        if (a >= 0 && a < size && b >= 0 && b < size) {
            return cells[a][b];
        }
        return null; // Return null if out of bounds
    }

    public int getSize() {
        return size;
    }
}