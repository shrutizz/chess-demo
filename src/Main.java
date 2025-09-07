import Chess.ChessUtility.ChessCoordinateConverter;
import Chess.DTOs.Move;
import Chess.DTOs.Piece;
import Chess.Factory.PieceFactory;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the piece name");
        String pieceName = scanner.next();
        System.out.println("Enter current coordinates in format alphaDigit e.g G1");
        String coordinate = scanner.next();

        ChessCoordinateConverter chessCoordinateConverter = new ChessCoordinateConverter();
        int[] rowCol = chessCoordinateConverter.toArrayIndex(coordinate);
        System.out.println("Converted coordinates are: "+ rowCol[0] + " and "+rowCol[1]);

        Piece piece = PieceFactory.getPiece(pieceName, "white",rowCol[0],rowCol[1]);
        List<Move> moves = piece.calcMoves();
        List<String> possibleMoves = new ArrayList<>();

        for (Move move : moves){
            possibleMoves.add(chessCoordinateConverter.toAlgebraicNotation(move.targetCol,move.targetRow));
        }
        System.out.println("possible moves for "+pieceName +" are: "+possibleMoves);

        //moves.forEach(chessCoordinateConverter::toAlgebraicNotation);

        }
    }