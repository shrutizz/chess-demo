package Chess.DTOs;

import Chess.Enums.Piecetype;

import java.util.List;

public abstract class Piece {

    public  String color;
    int row;
    int col;
    public  Piecetype piecetype;

    public Piece(){
        System.out.println("Default constructor");
    }

    public Piece(String color,int row, int col){
        this.color = color;
        this.row= row;
        this.col = col;
    }

    public abstract List<Move> moves(Piece[][] board);
    public abstract List<Move> calcMoves();
}