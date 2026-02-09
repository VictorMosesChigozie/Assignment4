package victormaze;

public class Tile {
    // Attributes of boolean 
    private boolean Blocked;
    private boolean Finished;

    // This is the Constructor to initialize the tile
    public Tile(boolean Blocked, boolean Finished) {
        this.Blocked = Blocked;
        this.Finished = Finished;
    }

    // Getters only 
    public boolean Blocked() {
        return Blocked;
    }

    public boolean Finished() {
        return Finished;
    }
    
   
}