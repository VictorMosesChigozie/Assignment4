package victormaze;

public class Player {
    // Attributes
    private int colunm;
    private int row;
    private int power;

    // organizer
    public Player(int startpower) {
        this.colunm = 0; //this starts at 0,0 
        this.row = 0;
        this.power = startpower;
    }

    // Process to update position 
    // These process only propose a move. Validation happens in Main.
    public void moveUp() {
        row++;
    }

    public void moveDown() {
        row--;
    }

    public void moveRight() {
        colunm++;
    }

    public void moveLeft() {
        colunm--;
    }
    
    // process to reduce energy on successful move 
    public void consumepower() {
        this.power--;
    }

    // This gets the required parameter
    public int getcolunm() { return colunm; }
    public int getrow() { return row; }
    public int getpower() { return power; }
}