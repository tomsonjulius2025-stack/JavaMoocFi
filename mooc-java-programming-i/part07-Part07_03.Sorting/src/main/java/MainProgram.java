
public class MainProgram {

    public static void main(String[] args) {
        // write your test code here
        int[] array = {3, 1, 5, 99, 3, 12};
    }
    
    public static  int smallest(int [] array){
        int smallest = array[0];
        for (int i = 0; i < array.length; i ++){
            if(smallest > array[i]){
                smallest = array[i];
            }
        }
        return smallest;
    }
    
    public static int indexOfSmallest(int [] array){
        int index = 0;
        for(int i = 0; i < array.length; i++){
            if(array[i] == smallest(array)){
                index = i;
                break;
            }
        }
        return index;
    }
    
    public static int indexOfSmallestFrom(int [] table, int startIndex){
        int j = 0;
        
        int [] newTable = new int [table.length -startIndex] ;
        //if 10 new 10-2 =8; if 10 new 10-9 =1;
        
        for (int i = startIndex; i < table.length; i++){
            
            newTable[j] = table[i]; 
            j++;
           
        }
        int smallestInNewTable = smallest(newTable);
        int index = 0;
        for (int i = 0; i < newTable.length; i++){
            if(smallestInNewTable == newTable[i]){
                index = i + startIndex;
                break;
            }
        }
        return index;
       
        
    }
    
    
    public static void swap(int [] array, int index1,int index2 ){
        int tempo = array[index1];
        array[index1] = array[index2];
        array[index2] = tempo;
    }
    
    public static void sort(int [] array){
        
            int smallest = smallest(array);
            int smallestIndex = 0;
            
            for (int i = 0; i< array.length; i++){
                smallestIndex = indexOfSmallestFrom(array, i);
                swap(array, smallestIndex, i);
                System.out.println(array.toString());
            }
            
        
    }
    
    

}
