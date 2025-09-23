package TicTacToc.Model;

import java.util.ArrayList;
import java.util.List;

  class Pair<K, V> {
    public final K key;
    public final V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }
}

public class Board {
  public  int size;
   public PlayingPiece[][] board;

    public Board(int size) {
        this.size = size;
        board = new PlayingPiece[size][size];
    }
    public boolean addPiece(int row, int col, PlayingPiece piece){
        if(row < 0 || row >= size || col < 0 || col >= size) {
            return false; // Invalid position
        }
        if(board[row][col]!= null) {
            return false; // Cell already occupied
        }
        board[row][col] = piece;
        return true; // Piece added successfully
    }
    public List<Pair<Integer, Integer>> getFreeCells() {
        List<Pair<Integer, Integer>> availableCells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == null) {
                    availableCells.add(new Pair<>(i, j));
                }
            }
        }
        return availableCells;
    }
 public  void printBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] != null) {
                    System.out.print(board[i][j].pieceType.name() + "   ");
                 } else {
                     System.out.print("    ");
 
                 }
                 System.out.print(" | ");
             }
             System.out.println();
 
        }
    }

}