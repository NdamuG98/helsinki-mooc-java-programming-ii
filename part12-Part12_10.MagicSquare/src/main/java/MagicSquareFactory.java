
public class MagicSquareFactory {

    public MagicSquare createMagicSquare(int size) {

        MagicSquare square = new MagicSquare(size);

        // implement the creation of a magic square with the Siamese method algorithm here
        int x = size/2; // col indexer
        int y = 0; // row indexer
        
        int num = 1;
        square.placeValue(x, y, num);

        for (int i = 0; i < size * size - 1 
                ; i++) {
            num = num + 1;
            int nextX = x + 1;  // go right
            int nextY = y - 1; // go up
            
            if (nextX >= size) nextX = 0;
            
            if (nextY < 0) nextY = size - 1;
            if (nextY >= size) nextY = 0;
            
            if (square.readValue(nextX, nextY) !=  0) {
                nextX = x;
                nextY = y + 1;
            }
            
            square.placeValue(nextX, nextY, num);
            x = nextX;
            y = nextY;
        }
        return square;
    }

}
