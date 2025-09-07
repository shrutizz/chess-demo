package Chess.ChessUtility;

public class ChessCoordinateConverter {

    /**
     * Converts integer chess coordinate like "G1" to int index coordinates.
     * Assumes coordinate as alphaChar+digit, where alphaChar corresponds to 'G' alphabet and digitChar corresponds to digit '1'.
     * @param coordinate The coordinate is String type corresponds to chess location e.g. G1
     * @return The array index (e.g., 3,4).
     * @throws IllegalArgumentException if coordinate is outside the valid size (2).
     */
    public int[] toArrayIndex(String coordinate){
        if(coordinate==null || coordinate.length()!=2){
            throw new IllegalArgumentException("Invalid coordinate, must be two characters, one letter and one digit. e.g. G1");
        }
        char alphaChar = coordinate.charAt(0);
        char digitChar = coordinate.charAt(1);

        if(alphaChar< 'A' || alphaChar>'H'|| digitChar<'1' || digitChar>'8')
            throw new IllegalArgumentException("Invalid coordinate. Must be col A-H and row 1-8");

        int col = alphaChar-'A';
        int row = 8-(digitChar-'0');
        return  new int[]{row,col};
    }

            /**
         * Converts integer x and y coordinates to algebraic chess notation.
         * Assumes x=0 corresponds to 'a' alpha and y=0 corresponds to digit '1'.
         * @param x The x-coordinate (0-7, where 0 is 'a' alpha).
         * @param y The y-coordinate (0-7, where 0 is digit '1').
         * @return The algebraic chess notation string (e.g., "a1", "h8").
         * @throws IllegalArgumentException if x or y are outside the valid range (0-7).
         */
        public String toAlgebraicNotation(int x, int y) {
            if (x < 0 || x > 7 || y < 0 || y > 7) {
                throw new IllegalArgumentException("Coordinates must be between 0 and 7 inclusive.");
            }
            // Convert x to alpha character ('a' to 'h')
            char alpha = (char) ('A' + x);

            // Convert y to digit character ('1' to '8')
            //char digit = (char) ('1' + y);
            char digit = (char) ('8'- y );

            //System.out.println(String.valueOf(alpha) + String.valueOf(digit));
            return String.valueOf(alpha) + String.valueOf(digit);
        }

}
