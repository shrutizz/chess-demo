package Chess.Tests;

import Chess.ChessUtility.ChessCoordinateConverter;
import Chess.DTOs.Move;
import Chess.DTOs.Piece;
import Chess.Factory.PieceFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class KingTest {

    Piece piece;
    ChessCoordinateConverter chessCoordinateConverter;
    String coordinate;

    @BeforeEach
    void setUp() {
        coordinate = "E5";
        chessCoordinateConverter = new ChessCoordinateConverter();
        int[] rowCol = chessCoordinateConverter.toArrayIndex(coordinate);
        System.out.println("Converted coordinates are: "+ rowCol[0] + " and "+rowCol[1]);
        piece = PieceFactory.getPiece("KING", "white",rowCol[0],rowCol[1]); // Position e5
    }

    @Test
    public void testKingPossibleMoves() {
        List<Move> moves = piece.calcMoves();
        List<String> possibleMoves = new ArrayList<>();
        for (Move move : moves){
            possibleMoves.add(chessCoordinateConverter.toAlgebraicNotation(move.targetCol,move.targetRow));
        }
        System.out.println("possible moves are: "+possibleMoves);
        // Total possible moves: 8
        assertEquals(8, possibleMoves.size());

        // Verify some specific moves are present
        assertTrue(possibleMoves.contains("D6"));
        assertTrue(possibleMoves.contains("E6"));
        assertTrue(possibleMoves.contains("F6"));
        assertTrue(possibleMoves.contains("D5"));
        assertTrue(possibleMoves.contains("E4"));
        assertTrue(possibleMoves.contains("F5"));
    }

}
