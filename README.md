Chess Piece Move Generator ♟️

A simple Java program that generates all possible moves for a given chess piece (KING, QUEEN, or PAWN) from its current position on the chessboard.

The program asks for:

Piece type (e.g., KING, QUEEN, PAWN)

Current position in algebraic notation (e.g., G1)

It then prints all the valid moves for that piece, ensuring moves stay within the board boundaries.

 Project Structure
src/
 ├── pieces/
 │    ├── King.java
 │    ├── Queen.java
 │    ├── Pawn.java
 │
 ├── factory/
 │    ├── PieceFactory.java
 │
 ├── utils/
 │    ├── ChessCoordinateConverter.java
 │
 ├── tests/
 │    ├── KingTest.java
 │    ├── QueenTest.java
 │    ├── PawnTest.java
 │
 └── Main.java

 Key Components
1. PieceFactory

Creates the correct piece object based on user input.

Example:

Piece piece = PieceFactory.getPiece("PAWN");

2. ChessCoordinateConverter

Converts between algebraic notation (e.g., G1) and board indexes (e.g., (6,0)).

Provides helper methods for bidirectional conversion.

3. Piece Classes

Each piece (PAWN, KING, QUEEN) has its own class implementing move logic.

Example:

KING → one square in any direction

QUEEN → horizontal, vertical, diagonal moves

PAWN → forward moves (with boundary check only)

4. Validation

Ensures that generated moves are within the 8x8 chessboard.

--How to Run

Clone the repository:

git clone https://github.com/shrutizz/chess-demo.git
cd src


Compile and run:

javac src/*.java -d out
java -cp out Main


Enter inputs when prompted:

Enter Piece Type (KING/QUEEN/PAWN): QUEEN
Enter Current Position (e.g., D4): D4


Output:

Possible moves for QUEEN at D4:
D5, D6, D7, D8, D3, D2, D1, C4, B4, A4, E4, F4, G4, H4,
C3, B2, A1, E5, F6, G7, H8, C5, B6, A7, E3, F2, G1

-- Testing

Each piece has its own test class:

KingTest

QueenTest

PawnTest

Run tests using your preferred Java test framework (JUnit recommended).

-- Future Enhancements

Support for knight, rook, and bishop.

Add pawn double-step and captures.

Unit tests for PieceFactory and ChessCoordinateConverter.

Interactive CLI with multiple moves in a session.
