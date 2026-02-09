package victormaze;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner keyboard = new Scanner(System.in);

        // Configurable size 
         // Give enough energy to solve it

        Maze maze = new Maze(10);
        Player player = new Player(20);

        System.out.println("Game Start! Try to find the exit.");
        
        boolean gameRunning = true;
        while (true) {
        
        // Game Loop
        while (gameRunning) {
            //  Check Win or Loss conditions
            if (player.getpower() <= 0) {
            	System.out.println("\nWhere do you want to go? (w/a/s/d) or q to quit:"); 
                break;
            }

            // To show current status
            System.out.println("Player position: (" + player.getcolunm() + ", " + player.getrow() + ")");
            System.out.println("Energy: " + player.getpower());
            System.out.print("Move (W/A/S/D/Q): "); 
            String userCommand = keyboard.next();

            if (userCommand.equalsIgnoreCase("w")) {
                // logic here
           } else if (userCommand.equalsIgnoreCase("s")) {
                // logic here
           }

            //this is to calculate the next position
            int nextX = player.getcolunm();
            int nextY = player.getrow();

            
            if (userCommand.equalsIgnoreCase("w")) {
                nextY++; 
            } else if (userCommand.equalsIgnoreCase("s")) {
                nextY--;
            } else if (userCommand.equalsIgnoreCase("d")) {
                nextX++;
            } else if (userCommand.equalsIgnoreCase("a")) {
                nextX--;
            } else {
                System.out.println("Invalid input. Use W, A, S, D.");
                continue; // restart loop
            }
            // Enforce Movement Rules and Check Boundaries  
              
            if (nextX < 0 || nextX >= maze.getSize() || nextY < 0 || nextY >= maze.getSize()) {
                System.out.println("You cannot leave the grid!");
               
                continue;
            }

            //  Check the Walls 
            Tile targetTile = maze.getTile(nextX, nextY);
            if (targetTile.Blocked()) {
                System.out.println("You hit a wall!"); 
                continue;
            }

         // Check the input string directly instead of using 'move'
            if (userCommand.equalsIgnoreCase("W")) player.moveUp();
            if (userCommand.equalsIgnoreCase("S")) player.moveDown();
            if (userCommand.equalsIgnoreCase("D")) player.moveRight();
            if (userCommand.equalsIgnoreCase("A")) player.moveLeft();

            // Reduce power
            player.consumepower();

            // verify Win Condition
            if (targetTile.Finished()) {
                System.out.println("Player position: (" + player.getcolunm() + ", " + player.getrow() + ")");
                System.out.println("Energy: " + player.getpower());
                System.out.println("You escaped the maze!"); 
                gameRunning = false;
            }
        }
        
        keyboard.close();
    }
}
}