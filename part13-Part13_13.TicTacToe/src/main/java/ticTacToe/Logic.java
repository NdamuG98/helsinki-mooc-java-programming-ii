
package ticTacToe;


public class Logic {

    private char[][] inputGrid;
    private char playerTurn;
    private int size;
    
    public Logic(int gridSize) {
        this.size = gridSize;
        this.inputGrid = new char[this.size][this.size];
        this.playerTurn = 'X'; // X always starts in TicTacToe
    }
    
    public void updatePlayerTurn() {
        if (this.playerTurn == 'X') {
            this.playerTurn = 'O';
        } else if (this.playerTurn == 'O') {
            this.playerTurn = 'X';
        }
    }
    
    public String getPlayerTurn() {
        return String.valueOf(this.playerTurn);
    }
    
    
    public boolean hasWon() {
        // row wins
        for (int i = 0; i < this.size; i++) {
            if (allEqual(this.inputGrid[i][0], this.inputGrid[i][1], 
                    this.inputGrid[i][2])) {
                return true;
            }
        }  
        
        // column wins
        for (int i = 0; i < this.size; i++) {
            if (allEqual(this.inputGrid[0][i], this.inputGrid[1][i], 
                    this.inputGrid[2][i])) {
                return true;
            }
        }
        
        // diagonal 1 wins
        if (allEqual(this.inputGrid[0][0], this.inputGrid[1][1], 
                this.inputGrid[2][2])) return true;

        // diagonal 2 wins
        if (allEqual(this.inputGrid[0][2], this.inputGrid[1][1], 
                this.inputGrid[2][0])) return true;
        
        return false;
    }
    
    public boolean allEqual (char a, char b, char c) {
        return a != '\u0000' && b == a && c == b;
    }
    
    
    public boolean playMove (int x, int y) {
        if (this.inputGrid[x][y] != '\u0000' || this.hasWon()) {
            return false;
        }
        this.inputGrid[x][y] = this.playerTurn;
        return true;
    }
}
