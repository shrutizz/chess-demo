package Chess.DTOs;

import java.util.ArrayList;
import java.util.List;

public class Queen extends Piece {

    public Queen(String color, int row, int col){
        super(color, row,col);
    }

    /**
     * @param board
     * @return
     */
    @Override
    public List<Move> moves(Piece[][] board) {
        return List.of();
    }

    /**
     * @return
     */
    @Override
    public List<Move> calcMoves() {
        List<Move> possibleMoves = new ArrayList<>();

        // Define directions for queen's movement (8 directions)
        int[] rowDirections = {-1, -1, -1, 0, 0, 1, 1, 1}; // Up, Up-Left, Up-Right, Left, Right, Down, Down-Left, Down-Right
        int[] colDirections = {-1, 0, 1, -1, 1, -1, 0, 1}; // Up, Up-Left, Up-Right, Left, Right, Down, Down-Left, Down-Right

        for (int i = 0; i < 8; i++) {
            int currentRow = row;
            int currentCol = col;

            // Move in the current direction until out of bounds
            while (true) {
                currentRow += rowDirections[i];
                currentCol += colDirections[i];

                // Check if the new position is within board boundaries
                if (currentRow >= 0 && currentRow < 8 &&
                        currentCol >= 0 && currentCol < 8) {
                    possibleMoves.add(new Move(currentRow, currentCol));
                } else {
                    break; // Out of bounds, stop moving in this direction
                }
            }
        }
        return possibleMoves;

    }

}
