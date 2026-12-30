/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author jjt
 */
public class List<Type> {
    private Type[] values;
    private int firstFreeIndex;

    public List() {
        this.values = (Type[]) new Object[10];
        this.firstFreeIndex = 0;
    }

    public void add(Type value) {
        //array grows when needed
        if (firstFreeIndex == values.length) {
            grow();
        }
        values[firstFreeIndex] = value;
        firstFreeIndex++;
    }

    public void grow() {
        int newSize = this.values.length + this.values.length / 2;
        Type[] newValues = (Type[]) new Object[newSize];

        //copying past contents
        for (int i = 0; i < values.length; i++) {
            newValues[i] = values[i];
        }

        this.values = newValues;

    }

    public boolean contains(Type value) {
//        for (int i = 0; i < values.length; i++) {
//            if (values[i].equals(value)) {
//                return true;
//            }
//        }
//        return false;
       int indexOfValue = indexOfValue(value);
       if(indexOfValue < 0 ){
           return false;
       }
       return true;
    }

    public int indexOfValue(Type value) {
        for (int i = 0; i < values.length; i++) {
            if (values[i] == value) {
                return i;
            }
        }
        return -1;
    }

    public void moveToTheLeft(int fromIndex) {
        for (int i = fromIndex; i < this.firstFreeIndex - 1; i++) {
                values[i] = values[i+1];
        }
    }
    
    public void remove(Type value){
        int indexOfValue = indexOfValue(value);
        moveToTheLeft(indexOfValue);
        this.firstFreeIndex--;
        values[firstFreeIndex] = null;
    }
    
    public Type value(int index){
        if(index >= values.length || index < 0){
            throw new ArrayIndexOutOfBoundsException("index " + index + " outside of [0, " + this.firstFreeIndex+ "]");
        }
        return values[index];
    }
    
    public int size(){
        return this.firstFreeIndex;
    }
}
