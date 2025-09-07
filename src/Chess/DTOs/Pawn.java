package Chess.DTOs;

import Chess.DTOs.Piece;

import java.util.ArrayList;
import java.util.List;

public class Pawn extends Piece{

    public Pawn(String color, int row, int col) {
        super(color,row, col);
        System.out.println("Creating Pawn object");
    }

    @Override
    public List<Move> moves(Piece[][] board) {
        List<Move> moves = new ArrayList<>();

        // White moves up (decreasing row), Black moves down (increasing row)
        int direction = this.color.equals("White") ? 1 : -1;
        // Normal one-square move
        int newRow = row + direction;
        if (newRow >= 0 && newRow < 8 && board[newRow][col] == null) {
            moves.add(new Move(newRow, col));
        }
        System.out.println("Inside Pawn class, new position is:"+ moves);
        return moves;
    }

    /**
     * @return
     */
    @Override
    public List<Move> calcMoves() {
        List<Move> moves = new ArrayList<>();

        // White moves up (decreasing row), Black moves down (increasing row)
        int direction = this.color.equals("white") ? 1 : -1;
        // Normal one-square move
        //System.out.println("direction: "+ direction);
        //System.out.println("Row: "+ row);
        int newRow = row + direction;
        //System.out.println("newRow: "+ newRow);
        if (newRow >= 0 && newRow < 8) {
            moves.add(new Move(newRow, col));
        }
        System.out.println("Inside Pawn class, new position is:"+ moves);
        return moves;
    }

}