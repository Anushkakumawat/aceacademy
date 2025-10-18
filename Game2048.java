package Assignment3;
import java.util.*;

/**
 * @filename - Game2048.java
 * @description - Entry point of my code
 * @author - Anushka Kumawat
 */
public class Game2048 {
    public static void main(String[] args) {
        Matrix game = new Matrix();
        Scanner scanner = new Scanner(System.in);

        System.out.println("""
                              Controls:
                              W: up
                              A: left
                              D: right
                              S: down
                              E: exit""");
                
                

        int leftMoves=0,rightMoves=0,upMoves=0,downMoves=0;
        String move;
        do {

            game.designMatrix();
            
            System.out.print("Enter key to shift: ");
            move = scanner.nextLine().trim().toUpperCase();

            switch (move) {
                case "W":
                    game.shift("up");
                    upMoves++;
                    break;
                case "A":
                    game.shift("left");
                    leftMoves++;
                    break;
                case "D":
                    game.shift("right");
                    rightMoves++;
                    break;
                case "S":
                    game.shift("down");
                    downMoves++;
                    break;
                case "E":
                    System.out.println("Game Exit!");
                    return;
                default:
                    System.out.println("Wrong key press!");
                    continue; 
            }

            game.generateRandom();
            System.out.println("Your Score : "+game.getScore());
            if(game.getMax()==2048){
                System.out.println("Congratulations! winner");
                System.out.println("Left moves: "+leftMoves+"\nRight moves : "+rightMoves+"\nUp moves : "+upMoves+"\nDown moves : "+downMoves);
                break;
            }
            if (game.GameOver()) {
                System.out.println("Game Over — No more moves!");
                System.out.println("Left moves: "+leftMoves+"\nRight moves : "+rightMoves+"\nUp moves : "+upMoves+"\nDown moves : "+downMoves);
                break;
            }
            

        } while (true);
    }
}