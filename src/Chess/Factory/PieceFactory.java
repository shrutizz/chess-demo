package Chess.Factory;

import Chess.DTOs.King;
import Chess.DTOs.Pawn;
import Chess.DTOs.Piece;
import Chess.DTOs.Queen;
import Chess.Enums.Piecetype;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class PieceFactory {

    private static final Map<String, Supplier<Piece>> creators = new HashMap<>();

    /*static{
        creators.put("PAWN", Pawn::new);
        creators.put("KING",King::new);
    }

    public static Piece getPiece(String piecetype){
        Supplier<Piece> creator = creators.get(piecetype.toUpperCase());
        if(creator == null){
            throw new IllegalArgumentException("Unknown piece: "+ piecetype);
        }
        return creator.get();
    }*/
    public static Piece getPiece(String piecetype,String color, int row,int col){
        if("PAWN".equalsIgnoreCase(piecetype)){
            return new Pawn(color,row,col);
        }
        else if("KING".equalsIgnoreCase(piecetype)){
            return new King(color,row,col);
        }
        else if("QUEEN".equalsIgnoreCase(piecetype)){
            return new Queen(color,row,col);
        }
        else
            throw new IllegalArgumentException("Unknown piece: "+ piecetype);
    }

}
