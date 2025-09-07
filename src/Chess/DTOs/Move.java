package Chess.DTOs;

public class Move {
    public int targetRow;
    public int targetCol;

    public Move(int targetRow, int targetCol) {
        this.targetRow = targetRow;
        this.targetCol = targetCol;
    }

    @Override
    public String toString() {
        return "(" + targetRow + ", " + targetCol + ")";
    }
}
