/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.ArrayList;
/**
 *
 * @author jjt
 */
public class Hashmap <K,V>{
    private ArrayList <Pair<K,V>> [] buckets;
    private int firstFreeIndex;
    
    public Hashmap(){
        this.firstFreeIndex = 0;
        this.buckets = (ArrayList<Pair<K,V>>[])new Object [32];
    }
    
    //hashing function index mapping;
    //we take the absolute value of the hashcode to prevent negative numbers 
    //we use the modulo operator with our array's length to bind it within arraybounds;
    public int getBucketIndex(K key){
        if (key == null){
            return 0; //standard practice to put null keys at index 0
        }
        return Math.abs(key.hashCode()) % buckets.length;
    }
    
    //finding a pair (internal helper)
    //given a key this method will find the exact pair object if it already exists inside a bucket;
    
    private Pair<K,V> getPairInBucket(K key, int bucketIndex){
        ArrayList<Pair<K,V> > bucket = buckets[bucketIndex];
        if(bucket.size() == 0){
            return null;
        }
        
        for (int i = 0; i < bucket.size(); i++){
            if(bucket.get(i).getKey().equals(key)){
                return bucket.get(i);
            }
        }
        return null;
    }
    
    //the add/ put method 
    public void put(K key, V value){
        //if key already exists we override its value
        //else we create  new pair and add it to the bucket list;
        int bucketIndex = getBucketIndex(key);
        
        //initialize the arrayList at this bucket slot if it doesnt exist yet;
        if(this.buckets[bucketIndex] == null){
            this.buckets[bucketIndex] = new ArrayList<Pair<K,V>>();
        }
        
        //check if the key already exists
        Pair<K,V> pairInBucket = getPairInBucket(key, bucketIndex);
        
        if(pairInBucket.getKey().equals(key)){
            pairInBucket.setValue(value);
        }else{
            this.buckets[bucketIndex].add(new Pair(key,value));
            this.firstFreeIndex++;
        }
    }
    
    //the get Method 
    //hash the key to find the correct bucketindex
    //check ifa pair with that key exists in the bucket
    //if ye s return its value else null;
    
    public V get(K key){
        int bucketIndex = getBucketIndex(key);
        Pair<K,V> pair = getPairInBucket(key,bucketIndex);
        
        if(pair == null){
            return null;
        }
        return pair.getValue();
    }
    
    public V remove(K key){
        //we hash the key to locate the bucket;
        //find the matching pair ,
        //remove it from the bucket's arraylist;
        //decrement our element counter
        int bucketIndex = getBucketIndex(key);
        ArrayList<Pair<K,V>> bucket = buckets[bucketIndex];
        
        if(bucket == null ){
            return null;
        }
        Pair <K,V> pairToRemove = getPairInBucket(key, bucketIndex);
        
        //remove the pair from the arrayList
        bucket.remove(pairToRemove);
        this.firstFreeIndex--;
        
        return pairToRemove.getValue();
        
    }
        
        
}
