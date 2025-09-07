package Chess.DTOs;

import java.util.ArrayList;
import java.util.List;

public class King extends Piece{

    public King(String color, int row, int col) {
        super(color,row, col);
        System.out.println("Creating King object");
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

        // Define the 8 possible directions for a king
        int[] rowOffsets = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] colOffsets = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < 8; i++) {
            int newRow = row + rowOffsets[i];
            int newCol = col + colOffsets[i];

            // Check if the new position is within board boundaries
            if (newRow >= 0 && newRow < 8 && newCol >= 0 && newCol < 8) {
                // For this simplified example, we're just adding all valid adjacent squares.
                   // possibleMoves.add(new int[]{newRow, newCol});
                possibleMoves.add(new Move(newRow,newCol));

            }
        }
        return possibleMoves;
    }
}
