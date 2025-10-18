package Assignment3;
import java.util.*;

public class Matrix {
    
    private int[][] board = new int[4][4];
    private Random rand = new Random();
    private int score=0;
    private int maxiNum=0;
    
    Matrix(){
        generateRandom();
        generateRandom();
    }
    void designMatrix() {
        System.out.println("-----------------------------");
        for (int i = 0; i < 4; i++) {
            System.out.print("|");
            for (int j = 0; j < 4; j++) {
                if (board[i][j] == 0)
                    System.out.printf("%6s|", " "); // Empty cell
                else
                    System.out.printf("%6d|", board[i][j]); // Print value
            }
            System.out.println();
            System.out.println("-----------------------------");
        }
    }

    void shift(String direction) {
        for (int i = 0; i < 4; i++) {
            int[] line = new int[4];
            int idx = 0;

            for (int j = 0; j < 4; j++) {
                int r = 0, c = 0;
                switch (direction.toLowerCase()) {
                    case "left":
                        r = i;
                        c = j;
                        break;
                    case "right":
                        r = i;
                        c = 3 - j;
                        break;
                    case "up":
                        r = j;
                        c = i;
                        break;
                    case "down":
                        r = 3 - j;
                        c = i;
                        break;
                }
                if (board[r][c] != 0)
                    line[idx++] = board[r][c];
            }

            for (int j = 0; j < 3; j++) {
                if (line[j] != 0 && line[j] == line[j + 1]) {
                    line[j] *= 2;
                    if(line[j]>maxiNum) maxiNum=line[j];
                    score+=line[j];
                    line[j + 1] = 0;
                }
            }

            int[] newLine = new int[4];
            idx = 0;
            for (int j = 0; j < 4; j++) {
                if (line[j] != 0)
                    newLine[idx++] = line[j];
            }

            for (int j = 0; j < 4; j++) {
                int r = 0, c = 0;
                switch (direction.toLowerCase()) {
                    case "left":
                        r = i;
                        c = j;
                        break;
                    case "right":
                        r = i;
                        c = 3 - j;
                        break;
                    case "up":
                        r = j;
                        c = i;
                        break;
                    case "down":
                        r = 3 - j;
                        c = i;
                        break;
                }
                board[r][c] = newLine[j];
            }
        }
    }

    void generateRandom() {
        int[][] emptyCells = new int[16][2];
        int emptyCount = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board[i][j] == 0) {
                    emptyCells[emptyCount][0] = i;
                    emptyCells[emptyCount][1] = j;
                    emptyCount++;
                }
            }
        }

        if (emptyCount == 0)
            return;

        int randomIndex = rand.nextInt(emptyCount);
        int row = emptyCells[randomIndex][0];
        int col = emptyCells[randomIndex][1];

        board[row][col] = (rand.nextInt(10) == 0) ? 4 : 2;
    }

    boolean GameOver() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board[i][j] == 0) {
                    return false;
                }
            }
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (j < 3 && board[i][j] == board[i][j + 1]) {
                    return false;
                }
                if (i < 3 && board[i][j] == board[i + 1][j]) {
                    return false;
                }
            }
        }

        return true;
    }
    int getScore(){
        return this.score;
    }
    int getMax(){
        return this.maxiNum;
    }
}

