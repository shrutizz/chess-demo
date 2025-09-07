package Chess.Tests;

import Chess.ChessUtility.ChessCoordinateConverter;
import Chess.DTOs.Move;
import Chess.DTOs.Piece;
import Chess.DTOs.Queen;
import Chess.Factory.PieceFactory;
//import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class QueenTest {

    Piece piece;
    ChessCoordinateConverter chessCoordinateConverter;
    String coordinate;

    @BeforeEach
    void setUp() {
        coordinate = "E5";
        chessCoordinateConverter = new ChessCoordinateConverter();
        int[] rowCol = chessCoordinateConverter.toArrayIndex(coordinate);
        System.out.println("Converted coordinates are: "+ rowCol[0] + " and "+rowCol[1]);
        piece = PieceFactory.getPiece("QUEEN", "white",rowCol[0],rowCol[1]); // Position e5
    }

    @Test
    public void testQueenPossibleMoves() {
        List<Move> moves = piece.calcMoves();
        List<String> possibleMoves = new ArrayList<>();
        for (Move move : moves){
            possibleMoves.add(chessCoordinateConverter.toAlgebraicNotation(move.targetCol,move.targetRow));
        }
        System.out.println("possible moves are: "+possibleMoves);
        // Total possible moves: 27 (4x7-1)
        assertEquals(27, possibleMoves.size());

        // Verify some specific moves are present
        assertTrue(possibleMoves.contains("E8")); // Vertical up
        assertTrue(possibleMoves.contains("E1")); // Vertical down
        assertTrue(possibleMoves.contains("A5")); // Horizontal left
        assertTrue(possibleMoves.contains("H5")); // Horizontal right
        assertTrue(possibleMoves.contains("A1")); // Diagonal
        assertTrue(possibleMoves.contains("H8")); // Diagonal
    }

}
