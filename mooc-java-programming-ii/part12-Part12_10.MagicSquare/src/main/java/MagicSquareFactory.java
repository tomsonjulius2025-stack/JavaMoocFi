
public class MagicSquareFactory {

    public MagicSquare createMagicSquare(int size) {

        MagicSquare square = new MagicSquare(size);

        // implement the creation of a magic square with the Siamese method algorithm here
        int j = (size - 1) / 2;
        int number = 1;
        int i = 0;
        
        int count = 0;
        
        

        //first number ;
        square.placeValue(j, i, number);
        

        while (count < size*size-1) {
            //number is incremented early
            number++;
            
            //calculate the tentative up and right position;
            int nextRow= i -1;
            int nextCol = j + 1;

            //wrap the boundaries for the tentative position
            if (nextRow < 0) {
                nextRow = size - 1;

            }
            if (nextCol >= size) {
                nextCol = 0;

            }
            
           //evaluate the positioning

            if (square.readValue(nextCol, nextRow) == 0) {
                //safe! confirm the move;
                i = nextRow;
                j = nextCol;
                
            } else {
                //occupied! drop one step down from the last safe position !!(i,j)
                i = i+1;
                if(i >= size){
                    i =0; //wrap off to the top row if we fall to the bottom
                }
                //j remains the same position;
               
            }
            square.placeValue(j, i, number);
           
            
            count++;
            

        }
        return square;
    }

}
